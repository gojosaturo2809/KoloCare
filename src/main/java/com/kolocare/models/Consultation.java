package com.kolocare.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultation")
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_consultation") private Long idConsultation;
    @Column(name = "id_patient") private Long idPatient;
    @Column(name = "id_medecin") private Long idMedecin;
    @Column(name = "id_etablissement") private Long idEtablissement;
    @Column(name = "date_consultation") private LocalDateTime dateConsultation = LocalDateTime.now();
    @Column(columnDefinition = "TEXT") private String motif;
    @Column(columnDefinition = "TEXT") private String observations;
    private String statut = "EN_COURS";
    @Column(name = "date_creation") private LocalDateTime dateCreation;
    @Column(name = "date_modification") private LocalDateTime dateModification;

    @PrePersist void onCreate() { dateCreation = LocalDateTime.now(); dateModification = dateCreation; }
    @PreUpdate void onUpdate() { dateModification = LocalDateTime.now(); }
    public Long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(Long v) { idConsultation = v; }
    public Long getIdPatient() { return idPatient; }
    public void setIdPatient(Long v) { idPatient = v; }
    public Long getIdMedecin() { return idMedecin; }
    public void setIdMedecin(Long v) { idMedecin = v; }
    public Long getIdEtablissement() { return idEtablissement; }
    public void setIdEtablissement(Long v) { idEtablissement = v; }
    public LocalDateTime getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDateTime v) { dateConsultation = v; }
    public String getMotif() { return motif; }
    public void setMotif(String v) { motif = v; }
    public String getObservations() { return observations; }
    public void setObservations(String v) { observations = v; }
    public String getStatut() { return statut; }
    public void setStatut(String v) { statut = v; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public LocalDateTime getDateModification() { return dateModification; }
}
