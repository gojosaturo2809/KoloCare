package com.kolocare.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medecin")
public class Medecin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMedecin;
    @Column(nullable = false, length = 100) private String nom;
    @Column(nullable = false, length = 100) private String prenom;
    @Column(name = "numero_ordre", unique = true) private String numeroOrdre;
    private String telephone;
    private String email;
    private boolean statut = true;
    @Column(name = "date_creation") private LocalDateTime dateCreation;

    @PrePersist void onCreate() { dateCreation = LocalDateTime.now(); }
    public Long getIdMedecin() { return idMedecin; }
    public void setIdMedecin(Long v) { idMedecin = v; }
    public String getNom() { return nom; }
    public void setNom(String v) { nom = v; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String v) { prenom = v; }
    public String getNumeroOrdre() { return numeroOrdre; }
    public void setNumeroOrdre(String v) { numeroOrdre = v; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String v) { telephone = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public boolean isStatut() { return statut; }
    public void setStatut(boolean v) { statut = v; }
    public LocalDateTime getDateCreation() { return dateCreation; }
}
