package com.kolocare.services;

import com.kolocare.models.Patient;
import com.kolocare.repository.PatientRepository;

import jakarta.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
@Transactional
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientRabbitProducer patientRabbitProducer;
    @Autowired
private ServletContext servletContext;
    public PatientService(PatientRepository patientRepository,
                          PatientRabbitProducer patientRabbitProducer) {
        this.patientRepository = patientRepository;
        this.patientRabbitProducer = patientRabbitProducer;
    }

    public Patient create(Patient patient) {
        validate(patient);
        Patient savedPatient = patientRepository.saveAndFlush(patient);
        patientRabbitProducer.sendPatientId(savedPatient.getId());
        return savedPatient;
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
       String storagePath = servletContext.getInitParameter("patient.storage.path");
   Path qrPath = Paths.get(
    storagePath,
    String.valueOf(id),
    "qr-code",
    id + "-qr-code.jpeg"
);
        patientRepository.deleteById(id);
        try {
            Files.deleteIfExists(qrPath);
        } catch (IOException e) {
         throw new IllegalStateException("Erreur lors de la suppression du fichier QR code", e);
        }
       
        return true;

    }

    private void validate(Patient patient) {
        if (patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenoms() == null || patient.getPrenoms().isBlank()) {
            throw new IllegalArgumentException("Le nom et les prenoms sont obligatoires");
        }
    }
}
