
create table if not exists users (
    id serial primary key ,
    email VARCHAR(50),
    mdp varchar(255) 
);

create table if not exists etablissements(
    id serial primary key , 
    nom VARCHAR(50)
);


create table if not exists consultations(
    id serial primary key ,
    medicin_id int not null ,
    patient_id int not null ,
    etablissement_id int not null ,
    constraint fk_medicin_id foreign key (medicin_id) references medicins(id),
    constraint fk_patient_id foreign key (patient_id ) references patients(id),
    constraint fk_etablissement_id foreign key (etablissement_id ) references etablissements(id)
);

create table if not exists parametres  (
    id serial primary key,
    libelle VARCHAR(255)
);
create table if not exists medicamanents  (
    id serial primary key,
    libelle VARCHAR(255)
);

create table if not exists param_consultations (
    id serial primary key ,
    consultation_id int not null ,
    constraint fk_con_id foreign key (consultation_id) references consultations(id)
);

create table if not exists param_consultations_fll (
    id serial primary key ,
    param_consultations_id int not null ,
    parametre_id int not null ,
    valeur decimal(10,2) not null ,
    constraint fk_param_consultation_id foreign key (param_consultations_id) references param_consultations(id),
    constraint fk_param_id foreign key (parametre_id) references parametres(id)
);

create table if not exists ordonnances(
    id serial primary key ,
    consultation_id int not null,
    constraint fk_consultation_id foreign key (consultation_id) references consultations(id)
) ;

CREATE TABLE ordonnances_fll (
    id SERIAL PRIMARY KEY,
    ordonnance_id INT NOT NULL,
    medicament_id INT NOT NULL,
    quantite INT NOT NULL,
    posologie VARCHAR(255) NOT NULL,
    date_debut DATE NOT NULL,
    duree INT NOT NULL,
    unite_duree VARCHAR(20) NOT NULL,

    FOREIGN KEY (ordonnance_id) REFERENCES ordonnances(id),
    FOREIGN KEY (medicament_id) REFERENCES medicamanents(id),

    CHECK (duree > 0),
    CHECK (unite_duree IN ('JOUR', 'SEMAINE', 'MOIS', 'ANNEE'))
);

INSERT INTO users (email, mdp) VALUES ('koto@gmail.com', 'password123');

INSERT INTO etablissements (nom) VALUES ('Hopital Central');
INSERT INTO etablissements (nom) VALUES ('Clinique Saint-Pierre');

INSERT INTO parametres (libelle) VALUES ('Tension artérielle');
INSERT INTO parametres (libelle) VALUES ('Fréquence cardiaque');

INSERT INTO medicamanents (libelle) VALUES ('Paracétamol');
INSERT INTO medicamanents (libelle) VALUES ('Ibuprofène');
INSERT INTO medicamanents (libelle) VALUES ('Amoxicilline');

INSERT INTO medicamanents (libelle) VALUES ('Oméprazole');
INSERT INTO medicamanents (libelle) VALUES ('Aspirine');




INSERT INTO medicins (nom, prenom , numero_telephone , mdp ,sexe_id) VALUES 
('Dr. Jean Dupont', 'Cardiologie', '0612345678', 'password123', 1),
('Dr. Marie Martin', 'Pédiatrie', '0623456789', 'password456', 2);
