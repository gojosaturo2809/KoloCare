package com.kolocare.services;

import com.kolocare.models.User;
import com.kolocare.models.Patient;
import com.kolocare.repository.UserRepository;
import com.kolocare.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;

    public AuthenticationService(UserRepository userRepository, PatientRepository patientRepository) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
    }

    public User register(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()) {
            throw new IllegalArgumentException("Le nom d'utilisateur et le mot de passe sont obligatoires");
        }
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Ce nom d'utilisateur existe deja");
        }
        user.setPasswordHash(PasswordUtil.hash(user.getPassword()));
        user.setPassword(null);
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("patient");
        }
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null || !PasswordUtil.verify(password, user.getPasswordHash())) {
            throw new IllegalArgumentException("Identifiants incorrects");
        }
        user.setPasswordHash(null);
        return user;
    }

    public User registerPatient(User user, Patient patient) {
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caracteres");
        }
        if (patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenoms() == null || patient.getPrenoms().isBlank()) {
            throw new IllegalArgumentException("Le nom et les prenoms sont obligatoires");
        }
        if (patient.getCin() == null || patient.getCin().isBlank()) {
            throw new IllegalArgumentException("Le numero CIN est obligatoire");
        }
        if (patient.getDateNaissance() == null || patient.getSexeId() == null
                || patient.getTelephone() == null || patient.getTelephone().isBlank()
                || patient.getAdresse() == null || patient.getAdresse().isBlank()) {
            throw new IllegalArgumentException("La date de naissance, le sexe, le telephone et l'adresse sont obligatoires");
        }

        user.setRole("patient");
        user.setPasswordHash(PasswordUtil.hash(user.getPassword()));
        user.setPassword(null);
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new IllegalArgumentException("L'adresse email est obligatoire");
        }
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Cette adresse email existe deja");
        }

        User savedUser = userRepository.save(user);
        patient.setUserId(savedUser.getId());
        patient.setEmail(user.getUsername());
        patientRepository.save(patient);
        savedUser.setPasswordHash(null);
        return savedUser;
    }
}
