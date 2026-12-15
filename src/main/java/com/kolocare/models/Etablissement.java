package com.kolocare.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "etablissement")
public class Etablissement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtablissement;
    @Column(nullable = false, length = 150) private String nom;
    @Column(name = "type_etablissement") private String typeEtablissement;
    @Column(columnDefinition = "TEXT") private String adresse;
    private String telephone;
    private String email;
    private boolean statut = true;
    @Column(name = "date_creation") private LocalDateTime dateCreation;

    @PrePersist void onCreate() { dateCreation = LocalDateTime.now(); }
    public Long getIdEtablissement() { return idEtablissement; }
    public void setIdEtablissement(Long v) { idEtablissement = v; }
    public String getNom() { return nom; }
    public void setNom(String v) { nom = v; }
    public String getTypeEtablissement() { return typeEtablissement; }
    public void setTypeEtablissement(String v) { typeEtablissement = v; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String v) { adresse = v; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String v) { telephone = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public boolean isStatut() { return statut; }
    public void setStatut(boolean v) { statut = v; }
    public LocalDateTime getDateCreation() { return dateCreation; }
}
