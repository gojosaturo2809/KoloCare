import propertiesReader from "properties-reader";

const properties = propertiesReader("src/config/app.properties");

export const config = {
  rabbitMq: {
    host: properties.get("spring.rabbitmq.host") as string,
    port: Number(properties.get("spring.rabbitmq.port")),
    username: properties.get("spring.rabbitmq.username") as string,
    password: properties.get("spring.rabbitmq.password") as string,
    queue: properties.get("rabbitmq.queue") as string,
  },

  patientApiUrl: properties.get("patient.api.url") as string,

  patientStoragePath:
    properties.get("patient.storage.path") as string,

  patientQrBaseUrl:
    properties.get("patient.qr.base.url") as string,

  patientQrFilename:
    properties.get("patient.qr.filename") as string,

  verificationIntervalMs:
    Number(properties.get("patient.verification.interval.seconds")) * 1000,
};
