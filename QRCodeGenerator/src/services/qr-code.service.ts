import QRCode from "qrcode";
import fs from "fs/promises";
import path from "path";
import { config } from "../config/config";

export async function generateQrCode(patientId: number): Promise<string> {

  const patientDirectory = path.join(
    config.patientStoragePath,
    patientId.toString()
  );

  const qrDirectory = path.join(
    patientDirectory,
    "qr-code"
  );

  await fs.mkdir(qrDirectory, { recursive: true });

  const filename = config.patientQrFilename.replace(
    "{id}",
    patientId.toString()
  );

  const qrFilePath = path.join(
    qrDirectory,
    filename
  );

  const patientUrl =
    `${config.patientQrBaseUrl}${patientId}`;

  await QRCode.toFile(qrFilePath, patientUrl);

  return qrFilePath;
}