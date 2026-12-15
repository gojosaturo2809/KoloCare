package com.kolocare.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ordonnance")
public class Ordonnance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ordonnance") private Long idOrdonnance;
    @Column(name = "id_consultation") private Long idConsultation;
    @Column(name = "date_creation") private LocalDateTime dateCreation;
    @Column(name = "date_validite") private LocalDate dateValidite;
    @Column(columnDefinition = "TEXT") private String observations;
    private String statut = "BROUILLON";

    @PrePersist void onCreate() { dateCreation = LocalDateTime.now(); }
    public Long getIdOrdonnance() { return idOrdonnance; }
    public void setIdOrdonnance(Long v) { idOrdonnance = v; }
    public Long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(Long v) { idConsultation = v; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public LocalDate getDateValidite() { return dateValidite; }
    public void setDateValidite(LocalDate v) { dateValidite = v; }
    public String getObservations() { return observations; }
    public void setObservations(String v) { observations = v; }
    public String getStatut() { return statut; }
    public void setStatut(String v) { statut = v; }
}
