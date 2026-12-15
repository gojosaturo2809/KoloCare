package com.kolocare.services;

import com.kolocare.models.*;
import com.kolocare.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ConsultationService {
    private final ConsultationRepository consultationRepository;
    private final ConsultationParametreRepository consultationParametreRepository;
    private final OrdonnanceRepository ordonnanceRepository;
    private final OrdonnanceFilleRepository ordonnanceFilleRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;
    private final EtablissementRepository etablissementRepository;
    private final MedecinEtablissementRepository affectationRepository;
    private final ParametreRepository parametreRepository;
    private final MedicamentRepository medicamentRepository;

    public ConsultationService(ConsultationRepository consultationRepository,
                               ConsultationParametreRepository consultationParametreRepository,
                               OrdonnanceRepository ordonnanceRepository,
                               OrdonnanceFilleRepository ordonnanceFilleRepository,
                               PatientRepository patientRepository,
                               MedecinRepository medecinRepository,
                               EtablissementRepository etablissementRepository,
                               MedecinEtablissementRepository affectationRepository,
                               ParametreRepository parametreRepository,
                               MedicamentRepository medicamentRepository) {
        this.consultationRepository = consultationRepository;
        this.consultationParametreRepository = consultationParametreRepository;
        this.ordonnanceRepository = ordonnanceRepository;
        this.ordonnanceFilleRepository = ordonnanceFilleRepository;
        this.patientRepository = patientRepository;
        this.medecinRepository = medecinRepository;
        this.etablissementRepository = etablissementRepository;
        this.affectationRepository = affectationRepository;
        this.parametreRepository = parametreRepository;
        this.medicamentRepository = medicamentRepository;
    }

    @Transactional(readOnly = true)
    public List<Consultation> findAll() { return consultationRepository.findAllByOrderByDateConsultationDesc(); }
    @Transactional(readOnly = true)
    public List<Medecin> activeMedecins() { return medecinRepository.findByStatutTrueOrderByNomAsc(); }
    @Transactional(readOnly = true)
    public List<Etablissement> activeEtablissements() { return etablissementRepository.findByStatutTrueOrderByNomAsc(); }
    @Transactional(readOnly = true)
    public List<Parametre> activeParametres() { return parametreRepository.findByStatutTrueOrderByNomAsc(); }
    @Transactional(readOnly = true)
    public List<Medicament> activeMedicaments() { return medicamentRepository.findByStatutTrueOrderByNomAsc(); }

    public Consultation create(Consultation consultation,
                               Long[] parametreIds, String[] valeursNumeriques,
                               String[] valeursTextes, String[] commentaires,
                               Long[] medicamentIds, String[] dosages, String[] doses,
                               String[] unitesDoses, String[] frequences, String[] durees,
                               String[] unitesDurees, String[] quantites, String[] voies,
                               String[] moments, String[] instructions,
                               java.time.LocalDate dateValidite, String ordonnanceObservations) {
        validateConsultation(consultation);
        Consultation saved = consultationRepository.save(consultation);

        saveParameters(saved.getIdConsultation(), parametreIds, valeursNumeriques, valeursTextes, commentaires);
        savePrescription(saved.getIdConsultation(), medicamentIds, dosages, doses, unitesDoses,
                frequences, durees, unitesDurees, quantites, voies, moments, instructions,
                dateValidite, ordonnanceObservations);
        return saved;
    }

    private void validateConsultation(Consultation c) {
        if (c.getIdPatient() == null || !patientRepository.existsById(c.getIdPatient()))
            throw new IllegalArgumentException("Le patient sélectionné est obligatoire");
        if (c.getIdMedecin() == null || medecinRepository.findById(c.getIdMedecin()).filter(Medecin::isStatut).isEmpty())
            throw new IllegalArgumentException("Le médecin sélectionné est invalide ou inactif");
        if (c.getIdEtablissement() == null || etablissementRepository.findById(c.getIdEtablissement()).filter(Etablissement::isStatut).isEmpty())
            throw new IllegalArgumentException("L'établissement sélectionné est invalide ou inactif");
        if (c.getDateConsultation() == null) c.setDateConsultation(LocalDateTime.now());
        if (!affectationRepository.existsValidAssignment(c.getIdMedecin(), c.getIdEtablissement(), c.getDateConsultation().toLocalDate()))
            throw new IllegalArgumentException("Ce médecin n'est pas affecté à cet établissement à cette date");
    }

    private void saveParameters(Long consultationId, Long[] ids, String[] numeriques,
                                String[] textes, String[] commentaires) {
        if (ids == null) return;
        for (int i = 0; i < ids.length; i++) {
            if (ids[i] == null) continue;
            String numeric = valueAt(numeriques, i);
            String text = valueAt(textes, i);
            if ((numeric == null || numeric.isBlank()) && (text == null || text.isBlank())) continue;
            Parametre p = parametreRepository.findById(ids[i]).orElseThrow(() -> new IllegalArgumentException("Paramètre invalide"));
            ConsultationParametre value = new ConsultationParametre();
            value.setIdConsultation(consultationId);
            value.setIdParametre(p.getIdParametre());
            if ("NUMERIQUE".equals(p.getTypeValeur())) {
                try { value.setValeurNumerique(new BigDecimal(numeric)); }
                catch (Exception e) { throw new IllegalArgumentException("Valeur numérique invalide pour " + p.getNom()); }
            } else {
                value.setValeurTexte(text);
            }
            value.setCommentaire(valueAt(commentaires, i));
            consultationParametreRepository.save(value);
        }
    }

    private void savePrescription(Long consultationId, Long[] medicamentIds, String[] dosages,
                                  String[] doses, String[] unitesDoses, String[] frequences,
                                  String[] durees, String[] unitesDurees, String[] quantites,
                                  String[] voies, String[] moments, String[] instructions,
                                  LocalDate dateValidite, String observations) {
        if (medicamentIds == null) return;
        Ordonnance ordonnance = null;
        for (int i = 0; i < medicamentIds.length; i++) {
            if (medicamentIds[i] == null) continue;
            Medicament medicament = medicamentRepository.findById(medicamentIds[i])
                    .filter(Medicament::isStatut)
                    .orElseThrow(() -> new IllegalArgumentException("Médicament invalide ou inactif"));
            if (blank(valueAt(frequences, i)).isEmpty()) throw new IllegalArgumentException("La fréquence est obligatoire pour chaque médicament");
            if (ordonnance == null) {
                ordonnance = new Ordonnance();
                ordonnance.setIdConsultation(consultationId);
                ordonnance.setDateValidite(dateValidite);
                ordonnance.setObservations(observations);
                ordonnance = ordonnanceRepository.save(ordonnance);
            }
            OrdonnanceFille line = new OrdonnanceFille();
            line.setIdOrdonnance(ordonnance.getIdOrdonnance());
            line.setIdMedicament(medicament.getIdMedicament());
            line.setNomMedicament(medicament.getNom());
            line.setDosage(valueAt(dosages, i));
            line.setDose(decimal(valueAt(doses, i)));
            line.setUniteDose(valueAt(unitesDoses, i));
            line.setFrequence(valueAt(frequences, i));
            line.setDuree(integer(valueAt(durees, i)));
            line.setUniteDuree(valueAt(unitesDurees, i));
            line.setQuantiteTotale(decimal(valueAt(quantites, i)));
            line.setVoieAdministration(valueAt(voies, i));
            line.setMomentPrise(valueAt(moments, i));
            line.setInstructions(valueAt(instructions, i));
            ordonnanceFilleRepository.save(line);
        }
    }

    private static String valueAt(String[] values, int index) { return values != null && index < values.length ? values[index] : null; }
    private static String blank(String value) { return value == null ? "" : value.trim(); }
    private static BigDecimal decimal(String value) { try { return blank(value).isEmpty() ? null : new BigDecimal(value); } catch (Exception e) { throw new IllegalArgumentException("Une valeur numérique de prescription est invalide"); } }
    private static Integer integer(String value) { try { return blank(value).isEmpty() ? null : Integer.valueOf(value); } catch (Exception e) { throw new IllegalArgumentException("La durée de prescription est invalide"); } }
}
