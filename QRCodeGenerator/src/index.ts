import { verifyPatientQrCodes } from "./services/patient.service";

async function main() {
  console.log("Démarrage du service patient...");

  try {
    await verifyPatientQrCodes();

    console.log("Vérification des QR codes terminée.");
  } catch (error) {
    console.error("Erreur :", error);
    process.exit(1);
  }
}

main();