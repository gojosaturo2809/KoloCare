package com.kolocare.models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ordonnance_fille")
public class OrdonnanceFille {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ordonnance_fille") private Long idOrdonnanceFille;
    @Column(name = "id_ordonnance") private Long idOrdonnance;
    @Column(name = "id_medicament") private Long idMedicament;
    @Column(name = "nom_medicament") private String nomMedicament;
    private String dosage;
    private BigDecimal dose;
    @Column(name = "unite_dose") private String uniteDose;
    private String frequence;
    private Integer duree;
    @Column(name = "unite_duree") private String uniteDuree;
    @Column(name = "quantite_totale") private BigDecimal quantiteTotale;
    @Column(name = "voie_administration") private String voieAdministration;
    @Column(name = "moment_prise") private String momentPrise;
    @Column(columnDefinition = "TEXT") private String instructions;

    public Long getIdOrdonnanceFille() { return idOrdonnanceFille; }
    public void setIdOrdonnanceFille(Long v) { idOrdonnanceFille = v; }
    public Long getIdOrdonnance() { return idOrdonnance; }
    public void setIdOrdonnance(Long v) { idOrdonnance = v; }
    public Long getIdMedicament() { return idMedicament; }
    public void setIdMedicament(Long v) { idMedicament = v; }
    public String getNomMedicament() { return nomMedicament; }
    public void setNomMedicament(String v) { nomMedicament = v; }
    public String getDosage() { return dosage; }
    public void setDosage(String v) { dosage = v; }
    public BigDecimal getDose() { return dose; }
    public void setDose(BigDecimal v) { dose = v; }
    public String getUniteDose() { return uniteDose; }
    public void setUniteDose(String v) { uniteDose = v; }
    public String getFrequence() { return frequence; }
    public void setFrequence(String v) { frequence = v; }
    public Integer getDuree() { return duree; }
    public void setDuree(Integer v) { duree = v; }
    public String getUniteDuree() { return uniteDuree; }
    public void setUniteDuree(String v) { uniteDuree = v; }
    public BigDecimal getQuantiteTotale() { return quantiteTotale; }
    public void setQuantiteTotale(BigDecimal v) { quantiteTotale = v; }
    public String getVoieAdministration() { return voieAdministration; }
    public void setVoieAdministration(String v) { voieAdministration = v; }
    public String getMomentPrise() { return momentPrise; }
    public void setMomentPrise(String v) { momentPrise = v; }
    public String getInstructions() { return instructions; }
    public void setInstructions(String v) { instructions = v; }
}
