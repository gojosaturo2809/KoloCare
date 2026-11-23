
package com.kolocare.services;

import com.kolocare.models.User;
import com.kolocare.models.Patient;
import com.kolocare.repository.UserRepository;
import com.kolocare.repository.PatientRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(
            UserRepository userRepository,
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom d'utilisateur et le mot de passe sont obligatoires");
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException(
                    "Ce nom d'utilisateur existe deja");
        }

        // Hash avec Spring Security
        user.setPasswordHash(passwordEncoder.encode(user.getPassword()));
        user.setPassword(null);

        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("patient");
        }

        User savedUser = userRepository.save(user);
        return sanitize(savedUser);
    }

    public User login(String username, String password) {

        User user = userRepository.findByUsername(username).orElse(null);

        if (user == null
                || !passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new IllegalArgumentException("Identifiants incorrects");
        }

        return sanitize(user);
    }

    public User registerPatient(User user, Patient patient) {

        if (user.getPassword() == null
                || user.getPassword().length() < 6) {
            throw new IllegalArgumentException(
                    "Le mot de passe doit contenir au moins 6 caracteres");
        }

        if (patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenoms() == null
                || patient.getPrenoms().isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom et les prenoms sont obligatoires");
        }

        if (patient.getCin() == null || patient.getCin().isBlank()) {
            throw new IllegalArgumentException(
                    "Le numero CIN est obligatoire");
        }

        if (patient.getDateNaissance() == null
                || patient.getSexeId() == null
                || patient.getTelephone() == null
                || patient.getTelephone().isBlank()
                || patient.getAdresse() == null
                || patient.getAdresse().isBlank()) {

            throw new IllegalArgumentException(
                    "La date de naissance, le sexe, le telephone et l'adresse sont obligatoires");
        }

        user.setRole("patient");

        // Hash avec Spring Security
        user.setPasswordHash(passwordEncoder.encode(user.getPassword()));
        user.setPassword(null);

        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new IllegalArgumentException(
                    "L'adresse email est obligatoire");
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException(
                    "Cette adresse email existe deja");
        }

        User savedUser = userRepository.save(user);

        patient.setUserId(savedUser.getId());
        patient.setEmail(user.getUsername());

        patientRepository.save(patient);

        return sanitize(savedUser);
    }

    private User sanitize(User user) {
        User result = new User();
        result.setId(user.getId());
        result.setUsername(user.getUsername());
        result.setRole(user.getRole());
        return result;
    }
}
