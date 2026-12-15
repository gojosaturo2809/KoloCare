package com.kolocare.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultation_parametre")
public class ConsultationParametre {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_consultation_parametre") private Long idConsultationParametre;
    @Column(name = "id_consultation") private Long idConsultation;
    @Column(name = "id_parametre") private Long idParametre;
    @Column(name = "valeur_numerique") private BigDecimal valeurNumerique;
    @Column(columnDefinition = "TEXT") private String valeurTexte;
    @Column(name = "date_mesure") private LocalDateTime dateMesure = LocalDateTime.now();
    @Column(columnDefinition = "TEXT") private String commentaire;

    public Long getIdConsultationParametre() { return idConsultationParametre; }
    public void setIdConsultationParametre(Long v) { idConsultationParametre = v; }
    public Long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(Long v) { idConsultation = v; }
    public Long getIdParametre() { return idParametre; }
    public void setIdParametre(Long v) { idParametre = v; }
    public BigDecimal getValeurNumerique() { return valeurNumerique; }
    public void setValeurNumerique(BigDecimal v) { valeurNumerique = v; }
    public String getValeurTexte() { return valeurTexte; }
    public void setValeurTexte(String v) { valeurTexte = v; }
    public LocalDateTime getDateMesure() { return dateMesure; }
    public void setDateMesure(LocalDateTime v) { dateMesure = v; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String v) { commentaire = v; }
}
