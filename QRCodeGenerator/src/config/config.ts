import propertiesReader from "properties-reader";

const properties = propertiesReader("src/config/app.properties");

export const config = {
  patientApiUrl: properties.get("patient.api.url") as string,

  patientStoragePath:
    properties.get("patient.storage.path") as string,

  patientQrBaseUrl:
    properties.get("patient.qr.base.url") as string,

  patientQrFilename:
    properties.get("patient.qr.filename") as string,
};