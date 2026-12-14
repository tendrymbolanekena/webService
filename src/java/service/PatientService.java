package service;

import dao.InsertionDao;
import javarabbit.RabbitConfig;
import javarabbit.RabbitProducer;
import model.Consultation;
import model.Patient;
import model.Sexe;
import java.util.List;

/** Opérations métier liées aux patients. */
public class PatientService {
    private final InsertionDao dao;

    public PatientService() { this(new InsertionDao()); }
    public PatientService(InsertionDao dao) { this.dao = dao; }

    public Patient inscrire(Patient patient, int sexeId) throws Exception {
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        if (sexe == null) return null;
        patient.setSexe(sexe);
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
        dao.delete(patient);
        return true;
    }
    public boolean modifier(Patient patient, int sexeId) {
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        if (sexe == null) return false;
        patient.setSexe(sexe);
        dao.update(patient);
        return true;
    }
    public List<Consultation> consultations(int patientId) {
        return dao.findAllByField(Consultation.class, "patientId", patientId);
    }

    
}
