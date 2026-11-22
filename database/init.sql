CREATE TABLE IF NOT EXISTS app_user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS sexe (
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(10) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS patient (
    id BIGSERIAL PRIMARY KEY,
    cin VARCHAR(100) UNIQUE,
    nom VARCHAR(100) NOT NULL,
    prenoms VARCHAR(150) NOT NULL,
    date_naissance DATE,
    email VARCHAR(100),
    id_sexe INTEGER REFERENCES sexe(id),
    telephone VARCHAR(100),
    adresse VARCHAR(255),
    id_user BIGINT REFERENCES app_user(id)
);

INSERT INTO sexe (libelle) VALUES ('Homme'), ('Femme'), ('Autre')
ON CONFLICT (libelle) DO NOTHING;


