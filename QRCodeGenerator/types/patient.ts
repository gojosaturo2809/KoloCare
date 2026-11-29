export interface Patient {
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