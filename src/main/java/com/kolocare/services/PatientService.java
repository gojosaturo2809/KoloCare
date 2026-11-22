package com.kolocare.services;

import com.kolocare.models.Patient;
import com.kolocare.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient create(Patient patient) {
        validate(patient);
        return patientRepository.save(patient);
    }

    public Patient findById(long id) {
        return patientRepository.findById(id).orElse(null);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient update(Patient patient) {
        if (patient.getId() <= 0) {
            throw new IllegalArgumentException("L'identifiant du patient est obligatoire");
        }
        validate(patient);
        if (!patientRepository.existsById(patient.getId())) {
            throw new IllegalArgumentException("Patient introuvable");
        }
        return patientRepository.save(patient);
    }

    public boolean delete(long id) {
        if (!patientRepository.existsById(id)) {
            return false;
        }
        patientRepository.deleteById(id);
        return true;
    }

    private void validate(Patient patient) {
        if (patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenoms() == null || patient.getPrenoms().isBlank()) {
            throw new IllegalArgumentException("Le nom et les prenoms sont obligatoires");
        }
    }
}
