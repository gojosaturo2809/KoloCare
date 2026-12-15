package com.kolocare.models;

import jakarta.persistence.*;

@Entity
@Table(name = "parametre")
public class Parametre {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametre") private Long idParametre;
    @Column(nullable = false, unique = true) private String code;
    @Column(nullable = false) private String nom;
    private String unite;
    @Column(name = "type_valeur") private String typeValeur;
    @Column(columnDefinition = "TEXT") private String description;
    private boolean statut = true;

    public Long getIdParametre() { return idParametre; }
    public void setIdParametre(Long v) { idParametre = v; }
    public String getCode() { return code; }
    public void setCode(String v) { code = v; }
    public String getNom() { return nom; }
    public void setNom(String v) { nom = v; }
    public String getUnite() { return unite; }
    public void setUnite(String v) { unite = v; }
    public String getTypeValeur() { return typeValeur; }
    public void setTypeValeur(String v) { typeValeur = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public boolean isStatut() { return statut; }
    public void setStatut(boolean v) { statut = v; }
}
