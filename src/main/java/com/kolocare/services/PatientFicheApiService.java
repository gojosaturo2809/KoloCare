package com.kolocare.services;

import com.kolocare.models.*;
import com.kolocare.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientFicheApiService {
    private final PatientRepository patientRepository;
    private final ConsultationRepository consultationRepository;
    private final ConsultationParametreRepository parametreValueRepository;
    private final ParametreRepository parametreRepository;
    private final OrdonnanceRepository ordonnanceRepository;
    private final OrdonnanceFilleRepository ordonnanceFilleRepository;
    private final MedecinRepository medecinRepository;
    private final EtablissementRepository etablissementRepository;

    public PatientFicheApiService(PatientRepository patientRepository,
                                  ConsultationRepository consultationRepository,
                                  ConsultationParametreRepository parametreValueRepository,
                                  ParametreRepository parametreRepository,
                                  OrdonnanceRepository ordonnanceRepository,
                                  OrdonnanceFilleRepository ordonnanceFilleRepository,
                                  MedecinRepository medecinRepository,
                                  EtablissementRepository etablissementRepository) {
        this.patientRepository = patientRepository;
        this.consultationRepository = consultationRepository;
        this.parametreValueRepository = parametreValueRepository;
        this.parametreRepository = parametreRepository;
        this.ordonnanceRepository = ordonnanceRepository;
        this.ordonnanceFilleRepository = ordonnanceFilleRepository;
        this.medecinRepository = medecinRepository;
        this.etablissementRepository = etablissementRepository;
    }

    public String findByIdAsJson(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElse(null);
        if (patient == null) return "{\"error\":\"Patient introuvable\"}";

        StringBuilder json = new StringBuilder();
        json.append("{\"patient\":");
        appendPatient(json, patient);
        json.append(",\"consultations\":[");

        List<Consultation> consultations = consultationRepository
                .findByIdPatientOrderByDateConsultationDesc(patientId);
        for (int i = 0; i < consultations.size(); i++) {
            if (i > 0) json.append(',');
            appendConsultation(json, consultations.get(i));
        }
        return json.append("]}").toString();
    }

    private void appendPatient(StringBuilder j, Patient p) {
        j.append("{")
                .append("\"id\":").append(p.getId())
                .append(",\"cin\":").append(q(p.getCin()))
                .append(",\"nom\":").append(q(p.getNom()))
                .append(",\"prenoms\":").append(q(p.getPrenoms()))
                .append(",\"dateNaissance\":").append(q(p.getDateNaissance()))
                .append(",\"email\":").append(q(p.getEmail()))
                .append(",\"telephone\":").append(q(p.getTelephone()))
                .append(",\"adresse\":").append(q(p.getAdresse()))
                .append("}");
    }

    private void appendConsultation(StringBuilder j, Consultation c) {
        j.append("{")
                .append("\"id\":").append(c.getIdConsultation())
                .append(",\"dateConsultation\":").append(q(c.getDateConsultation()))
                .append(",\"motif\":").append(q(c.getMotif()))
                .append(",\"observations\":").append(q(c.getObservations()))
                .append(",\"statut\":").append(q(c.getStatut()))
                .append(",\"medecin\":");
        appendMedecin(j, c.getIdMedecin());
        j.append(",\"etablissement\":");
        appendEtablissement(j, c.getIdEtablissement());
        j.append(",\"parametres\":[");
        List<ConsultationParametre> values = parametreValueRepository
                .findByIdConsultationOrderByDateMesureAsc(c.getIdConsultation());
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) j.append(',');
            ConsultationParametre value = values.get(i);
            Parametre parameter = parametreRepository.findById(value.getIdParametre()).orElse(null);
            j.append("{\"nom\":").append(q(parameter == null ? null : parameter.getNom()))
                    .append(",\"code\":").append(q(parameter == null ? null : parameter.getCode()))
                    .append(",\"unite\":").append(q(parameter == null ? null : parameter.getUnite()))
                    .append(",\"valeurNumerique\":").append(value.getValeurNumerique() == null ? "null" : value.getValeurNumerique())
                    .append(",\"valeurTexte\":").append(q(value.getValeurTexte()))
                    .append(",\"dateMesure\":").append(q(value.getDateMesure()))
                    .append(",\"commentaire\":").append(q(value.getCommentaire())).append('}');
        }
        j.append("],\"ordonnances\":[");
        List<Ordonnance> prescriptions = ordonnanceRepository
                .findByIdConsultationOrderByDateCreationDesc(c.getIdConsultation());
        for (int i = 0; i < prescriptions.size(); i++) {
            if (i > 0) j.append(',');
            appendOrdonnance(j, prescriptions.get(i));
        }
        j.append("]}");
    }

    private void appendMedecin(StringBuilder j, Long id) {
        Medecin m = medecinRepository.findById(id).orElse(null);
        if (m == null) { j.append("null"); return; }
        j.append("{\"id\":").append(m.getIdMedecin())
                .append(",\"nom\":").append(q(m.getNom()))
                .append(",\"prenom\":").append(q(m.getPrenom()))
                .append(",\"numeroOrdre\":").append(q(m.getNumeroOrdre())).append('}');
    }

    private void appendEtablissement(StringBuilder j, Long id) {
        Etablissement e = etablissementRepository.findById(id).orElse(null);
        if (e == null) { j.append("null"); return; }
        j.append("{\"id\":").append(e.getIdEtablissement())
                .append(",\"nom\":").append(q(e.getNom()))
                .append(",\"type\":").append(q(e.getTypeEtablissement()))
                .append(",\"adresse\":").append(q(e.getAdresse())).append('}');
    }

    private void appendOrdonnance(StringBuilder j, Ordonnance o) {
        j.append("{\"id\":").append(o.getIdOrdonnance())
                .append(",\"dateCreation\":").append(q(o.getDateCreation()))
                .append(",\"dateValidite\":").append(q(o.getDateValidite()))
                .append(",\"observations\":").append(q(o.getObservations()))
                .append(",\"statut\":").append(q(o.getStatut()))
                .append(",\"lignes\":[");
        List<OrdonnanceFille> lines = ordonnanceFilleRepository
                .findByIdOrdonnanceOrderByIdOrdonnanceFilleAsc(o.getIdOrdonnance());
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) j.append(',');
            OrdonnanceFille l = lines.get(i);
            j.append("{\"medicament\":").append(q(l.getNomMedicament()))
                    .append(",\"dosage\":").append(q(l.getDosage()))
                    .append(",\"dose\":").append(l.getDose() == null ? "null" : l.getDose())
                    .append(",\"uniteDose\":").append(q(l.getUniteDose()))
                    .append(",\"frequence\":").append(q(l.getFrequence()))
                    .append(",\"duree\":").append(l.getDuree() == null ? "null" : l.getDuree())
                    .append(",\"uniteDuree\":").append(q(l.getUniteDuree()))
                    .append(",\"quantiteTotale\":").append(l.getQuantiteTotale() == null ? "null" : l.getQuantiteTotale())
                    .append(",\"voieAdministration\":").append(q(l.getVoieAdministration()))
                    .append(",\"momentPrise\":").append(q(l.getMomentPrise()))
                    .append(",\"instructions\":").append(q(l.getInstructions())).append('}');
        }
        j.append("]}");
    }

    private static String q(Object value) {
        if (value == null) return "null";
        String text = String.valueOf(value);
        return "\"" + text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n") + "\"";
    }
}
