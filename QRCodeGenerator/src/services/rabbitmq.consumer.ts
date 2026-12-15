import amqp, { Channel, ConsumeMessage } from "amqplib";
import { config } from "../config/config";
import { generateQrCode } from "./qr-code.service";

function parsePatientId(message: ConsumeMessage): number {
  const rawId = message.content.toString().trim();
  const patientId = Number(rawId);

  if (!Number.isSafeInteger(patientId) || patientId <= 0) {
    throw new Error(`Identifiant patient RabbitMQ invalide : ${rawId}`);
  }

  return patientId;
}

export interface PatientConsumer {
  close(): Promise<void>;
}

export async function startPatientConsumer(): Promise<PatientConsumer> {
  const connection = await amqp.connect({
    hostname: config.rabbitMq.host,
    port: config.rabbitMq.port,
    username: config.rabbitMq.username,
    password: config.rabbitMq.password,
  });
  const channel: Channel = await connection.createChannel();

  await channel.assertQueue(config.rabbitMq.queue, { durable: true });
  await channel.prefetch(1);

  await channel.consume(config.rabbitMq.queue, async (message) => {
    if (!message) {
      return;
    }

    try {
      const patientId = parsePatientId(message);
      const qrFilePath = await generateQrCode(patientId);

      channel.ack(message);
      console.log(`QR généré pour le patient ${patientId} : ${qrFilePath}`);
    } catch (error) {
      console.error("Erreur de traitement du message RabbitMQ :", error);
      channel.nack(message, false, false);
    }
  });

  console.log(`Consumer RabbitMQ actif sur la queue ${config.rabbitMq.queue}`);

  return {
    async close() {
      await channel.close();
      await connection.close();
    },
  };
}
