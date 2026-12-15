package com.kolocare.models;

import jakarta.persistence.*;

@Entity
@Table(name = "medicament")
public class Medicament {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicament") private Long idMedicament;
    @Column(nullable = false) private String nom;
    @Column(name = "principe_actif") private String principeActif;
    @Column(name = "dosage_reference") private String dosageReference;
    @Column(name = "forme_pharmaceutique") private String formePharmaceutique;
    @Column(name = "voie_administration") private String voieAdministration;
    private String laboratoire;
    @Column(columnDefinition = "TEXT") private String description;
    private boolean statut = true;

    public Long getIdMedicament() { return idMedicament; }
    public void setIdMedicament(Long v) { idMedicament = v; }
    public String getNom() { return nom; }
    public void setNom(String v) { nom = v; }
    public String getPrincipeActif() { return principeActif; }
    public void setPrincipeActif(String v) { principeActif = v; }
    public String getDosageReference() { return dosageReference; }
    public void setDosageReference(String v) { dosageReference = v; }
    public String getFormePharmaceutique() { return formePharmaceutique; }
    public void setFormePharmaceutique(String v) { formePharmaceutique = v; }
    public String getVoieAdministration() { return voieAdministration; }
    public void setVoieAdministration(String v) { voieAdministration = v; }
    public String getLaboratoire() { return laboratoire; }
    public void setLaboratoire(String v) { laboratoire = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public boolean isStatut() { return statut; }
    public void setStatut(boolean v) { statut = v; }
}
