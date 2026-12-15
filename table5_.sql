

ALTER TABLE patients
    ALTER COLUMN idpersonne TYPE INTEGER
    USING NULLIF(idpersonne, '')::INTEGER;

ALTER TABLE medicins
    ALTER COLUMN idpersonne TYPE INTEGER
    USING NULLIF(idpersonne, '')::INTEGER;

ALTER TABLE patients DROP CONSTRAINT IF EXISTS fk_patients_sexe;
ALTER TABLE medicins DROP CONSTRAINT IF EXISTS fk_medicins_sexe;

ALTER TABLE patients
    DROP COLUMN IF EXISTS nom,
    DROP COLUMN IF EXISTS prenom,
    DROP COLUMN IF EXISTS sexe_id,
    DROP COLUMN IF EXISTS numero_telephone,
    DROP COLUMN IF EXISTS date_naissance,
    DROP COLUMN IF EXISTS adresse,
    DROP COLUMN IF EXISTS email;

ALTER TABLE medicins
    DROP COLUMN IF EXISTS nom,
    DROP COLUMN IF EXISTS prenom,
    DROP COLUMN IF EXISTS sexe_id,
    DROP COLUMN IF EXISTS numero_telephone,
    DROP COLUMN IF EXISTS date_naissance,
    DROP COLUMN IF EXISTS adresse,
    DROP COLUMN IF EXISTS email;


WITH nouvelle_personne AS (
    INSERT INTO personnes (
        nom, prenom, sexe_id, numero_telephone,
        date_naissance, adresse, email
    )
    SELECT
        'Martin', 'Claire', s.id, '0612345678',
        DATE '1985-04-12', '12 rue des Lilas, Paris',
        'claire.martin@example.test'
    FROM sexes s
    WHERE s.nom = 'Feminin'
    RETURNING id
)
INSERT INTO medicins (idpersonne, mdp)
SELECT id, 'Demo123!'
FROM nouvelle_personne
RETURNING id, idpersonne;

ALTER TABLE consultations ADD COLUMN daty DATE DEFAULT CURRENT_DATE;



    
