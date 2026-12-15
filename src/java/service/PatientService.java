package service;

import dao.InsertionDao;
import javarabbit.RabbitConfig;
import javarabbit.RabbitProducer;
import model.Consultation;
import model.Patient;
import model.Medicin;
import model.Personne;
import model.Sexe;
import java.util.List;

/** Opérations métier liées aux patients. */
public class PatientService {
    private final InsertionDao dao;

    public PatientService() { this(new InsertionDao()); }
    public PatientService(InsertionDao dao) { this.dao = dao; }

    public Patient inscrire(Patient patient, int sexeId) throws Exception {
        if (patient == null || patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenom() == null || patient.getPrenom().isBlank()
                || patient.getNumeroTelephone() == null || patient.getNumeroTelephone().isBlank()
                || patient.getDateNaissance() == null || patient.getAdresse() == null || patient.getAdresse().isBlank()
                || patient.getEmail() == null || patient.getEmail().isBlank()
                || patient.getMdp() == null || patient.getMdp().isBlank()) return null;
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        if (sexe == null) return null;
        Personne personne = new Personne();
        personne.setNom(patient.getNom());
        personne.setPrenom(patient.getPrenom());
        personne.setSexe(sexe);
        personne.setNumeroTelephone(patient.getNumeroTelephone());
        personne.setDateNaissance(patient.getDateNaissance());
        personne.setAdresse(patient.getAdresse());
        personne.setEmail(patient.getEmail());
        patient.setPersonne(dao.insert(personne));
        Patient saved = dao.insert(patient);
        RabbitConfig config = new RabbitConfig("localhost", 5672, "guest", "guest");
        new RabbitProducer(config).send("commandes", String.valueOf(saved.getId()));
        return saved;
    }

    public List<Patient> lister() { return dao.findAll(Patient.class); }
    public Patient trouver(int id) { return dao.findById(Patient.class, id); }
    public boolean supprimer(int id) {
        Patient patient = trouver(id);
        if (patient == null) return false;
        Personne personne = patient.getPersonne();
        dao.delete(patient);
        if (personne != null && dao.findAllByField(Medicin.class, "personne.id", personne.getId()).isEmpty()) {
            dao.delete(personne);
        }
        return true;
    }
    public boolean modifier(Patient patient, int sexeId) {
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        Patient existing = patient == null || patient.getId() == null ? null : trouver(patient.getId());
        if (sexe == null || existing == null || patient.getNom() == null || patient.getNom().isBlank()
                || patient.getPrenom() == null || patient.getPrenom().isBlank()
                || patient.getNumeroTelephone() == null || patient.getNumeroTelephone().isBlank()
                || patient.getDateNaissance() == null || patient.getAdresse() == null || patient.getAdresse().isBlank()
                || patient.getEmail() == null || patient.getEmail().isBlank()) return false;
        Personne personne = existing.getPersonne();
        personne.setNom(patient.getNom());
        personne.setPrenom(patient.getPrenom());
        personne.setSexe(sexe);
        personne.setNumeroTelephone(patient.getNumeroTelephone());
        personne.setDateNaissance(patient.getDateNaissance());
        personne.setAdresse(patient.getAdresse());
        personne.setEmail(patient.getEmail());
        existing.setMdp(patient.getMdp() == null || patient.getMdp().isBlank() ? existing.getMdp() : patient.getMdp());
        dao.update(personne);
        dao.update(existing);
        return true;
    }
    public List<Consultation> consultations(int patientId) {
        return dao.findAllByField(Consultation.class, "patientId", patientId);
    }

    
}
