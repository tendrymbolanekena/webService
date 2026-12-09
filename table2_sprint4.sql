
create table if not exists user (
    id serial primary key ,
    email VARCHAR(50),
    mdp varchar(255) 
)

create table if not exists etablissements(
    id serial primary key , 
    nom VARCHAR(50)
);


create table if not exists consultations(
    id serial primary key ,
    medicin_id int not null ,
    patient_id int not null ,
    etablissement_id int not null ,
    constraint fk_medicin_id foreign key (medicin_id ) medicins(id),
    constraint fk_patient_id foreign key (patient_id ) patients(id)
    constraint fk_etablissement_id foreign key (etablissement_id ) etablissements(id)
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
    constraint fk_con_id foreign key (consultation_id) consultations(id)
);

create table if not exists param_consultations_fll (
    id serial primary key ,
    param_consultations_id int not null ,
    parametre_id int not null ,
    valeur decimal(10,2) not null ,
    constraint fk_param_consultation_id foreign key (param_consultation_id) param_consultations(id) ,
    constraint fk_param_id foreign key (parametre_id) parametres(id) ,
);

create table if not exists ordonnances(
    id serial primary key ,
    consultation_id int not null,
    constraint fk_consultation_id foreign key (consultation_id) consultations(id)
) 

create table if not exists ordonnances_fll(
    id serial primary key ,
    ordonnance_id int not null ,
    medicament_id int not null ,
    quantite int not null ,
    posologie varchar(255) not null ,
    date_debut date not null ,
    date_fin date not null ,
    constraint fk_ordonnance_id foreign key (ordonnance_id) ordonnances(id) ,
    constraint fk_medicament_id foreign key (medicament_id) medicamanents(id)
);


