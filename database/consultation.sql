-- ============================================================
-- KOLOCARE - Tables de consultation
-- Pré-requis : la table patient(id) existe déjà.
-- PostgreSQL
-- ============================================================

CREATE TABLE IF NOT EXISTS etablissement (
    id_etablissement BIGSERIAL PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    type_etablissement VARCHAR(100),
    adresse TEXT,
    telephone VARCHAR(50),
    email VARCHAR(150),
    statut BOOLEAN NOT NULL DEFAULT TRUE,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS medecin (
    id_medecin BIGSERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    numero_ordre VARCHAR(100) UNIQUE,
    telephone VARCHAR(50),
    email VARCHAR(150),
    statut BOOLEAN NOT NULL DEFAULT TRUE,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS medecin_etablissement (
    id_affectation BIGSERIAL PRIMARY KEY,
    id_medecin BIGINT NOT NULL REFERENCES medecin(id_medecin),
    id_etablissement BIGINT NOT NULL REFERENCES etablissement(id_etablissement),
    date_debut DATE NOT NULL,
    date_fin DATE,
    statut BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_affectation_dates
        CHECK (date_fin IS NULL OR date_fin >= date_debut),
    CONSTRAINT uq_medecin_etablissement_debut
        UNIQUE (id_medecin, id_etablissement, date_debut)
);

CREATE TABLE IF NOT EXISTS consultation (
    id_consultation BIGSERIAL PRIMARY KEY,
    id_patient BIGINT NOT NULL REFERENCES patient(id),
    id_medecin BIGINT NOT NULL REFERENCES medecin(id_medecin),
    id_etablissement BIGINT NOT NULL REFERENCES etablissement(id_etablissement),
    date_consultation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    motif TEXT,
    observations TEXT,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    date_modification TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  
);

CREATE TABLE IF NOT EXISTS parametre (
    id_parametre BIGSERIAL PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    nom VARCHAR(150) NOT NULL,
    unite VARCHAR(30),
    type_valeur VARCHAR(20) NOT NULL,
    description TEXT,
    statut BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_parametre_type_valeur
        CHECK (type_valeur IN ('NUMERIQUE', 'TEXTE'))
);

CREATE TABLE IF NOT EXISTS consultation_parametre (
    id_consultation_parametre BIGSERIAL PRIMARY KEY,
    id_consultation BIGINT NOT NULL REFERENCES consultation(id_consultation),
    id_parametre BIGINT NOT NULL REFERENCES parametre(id_parametre),
    valeur_numerique NUMERIC(12, 4),
    valeur_texte TEXT,
    date_mesure TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    commentaire TEXT,
    CONSTRAINT ck_consultation_parametre_valeur
        CHECK (
            (valeur_numerique IS NOT NULL AND valeur_texte IS NULL)
            OR (valeur_numerique IS NULL AND valeur_texte IS NOT NULL)
        )
);

CREATE TABLE IF NOT EXISTS medicament (
    id_medicament BIGSERIAL PRIMARY KEY,
    nom VARCHAR(200) NOT NULL,
    principe_actif VARCHAR(200),
    dosage_reference VARCHAR(100),
    forme_pharmaceutique VARCHAR(100),
    voie_administration VARCHAR(100),
    laboratoire VARCHAR(150),
    description TEXT,
    statut BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS ordonnance (
    id_ordonnance BIGSERIAL PRIMARY KEY,
    id_consultation BIGINT NOT NULL REFERENCES consultation(id_consultation),
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    date_validite DATE,
    observations TEXT,
    
    CONSTRAINT ck_ordonnance_validite
        CHECK (date_validite IS NULL OR date_validite >= date_creation::DATE)
);

CREATE TABLE IF NOT EXISTS ordonnance_fille (
    id_ordonnance_fille BIGSERIAL PRIMARY KEY,
    id_ordonnance BIGINT NOT NULL REFERENCES ordonnance(id_ordonnance),
    id_medicament BIGINT NOT NULL REFERENCES medicament(id_medicament),

    -- Copie conservée au moment de la prescription.
    nom_medicament VARCHAR(200) NOT NULL,
    dosage VARCHAR(100),
    dose NUMERIC(12, 4),
    unite_dose VARCHAR(30),
    frequence VARCHAR(100) NOT NULL,
    duree INTEGER,
    unite_duree VARCHAR(30),
    quantite_totale NUMERIC(12, 4),
    voie_administration VARCHAR(100),
    moment_prise VARCHAR(100),
    instructions TEXT,

    CONSTRAINT ck_ordonnance_fille_dose
        CHECK (dose IS NULL OR dose > 0),
    CONSTRAINT ck_ordonnance_fille_duree
        CHECK (duree IS NULL OR duree > 0),
    CONSTRAINT ck_ordonnance_fille_quantite
        CHECK (quantite_totale IS NULL OR quantite_totale > 0)
);

-- Index utiles pour les consultations et les prescriptions.
CREATE INDEX IF NOT EXISTS idx_consultation_patient
    ON consultation(id_patient);

CREATE INDEX IF NOT EXISTS idx_consultation_medecin
    ON consultation(id_medecin);

CREATE INDEX IF NOT EXISTS idx_consultation_etablissement
    ON consultation(id_etablissement);

CREATE INDEX IF NOT EXISTS idx_consultation_parametre_consultation
    ON consultation_parametre(id_consultation);

CREATE INDEX IF NOT EXISTS idx_ordonnance_consultation
    ON ordonnance(id_consultation);

CREATE INDEX IF NOT EXISTS idx_ordonnance_fille_ordonnance
    ON ordonnance_fille(id_ordonnance);

-- Paramètres médicaux de base.
INSERT INTO parametre (code, nom, unite, type_valeur, description)
VALUES
    ('TEMPERATURE', 'Température corporelle', '°C', 'NUMERIQUE', NULL),
    ('POULS', 'Pouls', 'bpm', 'NUMERIQUE', NULL),
    ('TENSION_SYSTOLIQUE', 'Tension artérielle systolique', 'mmHg', 'NUMERIQUE', NULL),
    ('TENSION_DIASTOLIQUE', 'Tension artérielle diastolique', 'mmHg', 'NUMERIQUE', NULL),
    ('FREQUENCE_RESPIRATOIRE', 'Fréquence respiratoire', 'rpm', 'NUMERIQUE', NULL),
    ('SATURATION_OXYGENE', 'Saturation en oxygène', '%', 'NUMERIQUE', NULL),
    ('POIDS', 'Poids', 'kg', 'NUMERIQUE', NULL),
    ('TAILLE', 'Taille', 'cm', 'NUMERIQUE', NULL),
    ('IMC', 'Indice de masse corporelle', 'kg/m2', 'NUMERIQUE', NULL),
    ('GLYCEMIE', 'Glycémie', 'g/L', 'NUMERIQUE', NULL),
    ('AUTRE', 'Autre paramètre', NULL, 'TEXTE', NULL)
ON CONFLICT (code) DO NOTHING;
