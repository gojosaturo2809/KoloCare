package com.kolocare.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "medecin_etablissement")
public class MedecinEtablissement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_affectation") private Long idAffectation;
    @Column(name = "id_medecin") private Long idMedecin;
    @Column(name = "id_etablissement") private Long idEtablissement;
    @Column(name = "date_debut") private LocalDate dateDebut;
    @Column(name = "date_fin") private LocalDate dateFin;
    private boolean statut = true;

    public Long getIdAffectation() { return idAffectation; }
    public void setIdAffectation(Long v) { idAffectation = v; }
    public Long getIdMedecin() { return idMedecin; }
    public void setIdMedecin(Long v) { idMedecin = v; }
    public Long getIdEtablissement() { return idEtablissement; }
    public void setIdEtablissement(Long v) { idEtablissement = v; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate v) { dateDebut = v; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate v) { dateFin = v; }
    public boolean isStatut() { return statut; }
    public void setStatut(boolean v) { statut = v; }
}
