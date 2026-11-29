import { config } from "../config/config";
import { generateQrCode } from "./qr-code.service";
import fs from "fs/promises";
import path from "path";

interface Patient {
  id: number;
  cin: string;
  nom: string;
  prenoms: string;
  dateNaissance: [number, number, number];
  email: string;
  sexeId: number;
  telephone: string;
  adresse: string;
  userId: number;
}

interface PatientApiResponse {
  view: string;
  attributes: {
    patients: Patient[];
  };
}

export async function getPatients(): Promise<Patient[]> {

  const response = await fetch(config.patientApiUrl);

  if (!response.ok) {
    throw new Error(
      `Erreur API patients : ${response.status}`
    );
  }

  const data =
    await response.json() as PatientApiResponse;

  return data.attributes.patients;
}


export async function verifyPatientQrCodes(): Promise<void> {

  const patients = await getPatients();

  for (const patient of patients) {

    const patientDirectory =
      path.join(
        config.patientStoragePath,
        patient.id.toString()
      );

    const qrFilePath =
      path.join(
        patientDirectory,
        "qr-code",
        config.patientQrFilename.replace(
          "{id}",
          patient.id.toString()
        )
      );

    try {

      await fs.access(qrFilePath);

      console.log(
        `QR déjà existant pour patient ${patient.id}`
      );

    } catch {

      console.log(
        `QR absent pour patient ${patient.id}`
      );

      await generateQrCode(patient.id);
    }
  }
}