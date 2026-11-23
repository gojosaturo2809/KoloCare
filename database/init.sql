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


-- ==========================================
-- UTILISATEURS DE TEST
-- ==========================================

INSERT INTO app_user (username, password_hash, role)
VALUES
(
    'admin',
    '$2b$12$zfDXrZgef5LDVJeEQPoji.y1OeM92HrD0.coURT7Wh0lbm.xolC1a',
    'admin'
),
(
    'patient1',
    '$2b$12$PHC02XENUaej5qgc.eC6LO89iHAyPAleY8fxlXiJGV/ES6yehD6Bm',
    'patient'
),
(
    'patient2',
    '$2b$12$wQ6ZydPC4Yp/emdbXyVWpeEvuhBianulhRcI5P6RilIqevug6xpXa',
    'patient'
),
(
    'patient3',
    '$2b$12$Lb385MyQwUKbvdIoLC88qu0uAF94lBC4N1K4/G7Z/Xf.Lf1zESAA.',
    'patient'
)
ON CONFLICT (username) DO UPDATE
SET password_hash = EXCLUDED.password_hash,
    role = EXCLUDED.role;


-- ==========================================
-- patientS DE TEST
-- ==========================================

INSERT INTO patient
(
    cin,
    nom,
    prenoms,
    date_naissance,
    email,
    id_sexe,
    telephone,
    adresse,
    id_user
)
VALUES
(
    '101234567890',
    'RAKOTO',
    'Jean Martin',
    '1998-05-14',
    'jean.martin@example.com',
    (SELECT id FROM sexe WHERE libelle = 'Homme'),
    '034 12 345 67',
    'Antananarivo',
    (SELECT id FROM app_user WHERE username = 'patient1')
),
(
    '102345678901',
    'RABE',
    'Sarah Marie',
    '2001-09-22',
    'sarah.marie@example.com',
    (SELECT id FROM sexe WHERE libelle = 'Femme'),
    '032 45 678 90',
    'Fianarantsoa',
    (SELECT id FROM app_user WHERE username = 'patient2')
),
(
    '103456789012',
    'ANDRIANA',
    'Lucas',
    '1995-02-10',
    'lucas.andriana@example.com',
    (SELECT id FROM sexe WHERE libelle = 'Homme'),
    '033 56 789 01',
    'Toamasina',
    (SELECT id FROM app_user WHERE username = 'patient3')
);