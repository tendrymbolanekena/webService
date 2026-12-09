package controller;

import annotation.Controller;
import annotation.Param;
import annotation.ToJson;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Consultation;
import model.Patient;
import view.ModelAndView;
import java.util.List;
import util.Mysession;
import annotation.Roles;
import javarabbit.*;

@Controller
public class PatientController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/inscription/patient", methode = "POST")
    public ModelAndView inscrirePatient(Patient patient, Mysession session) throws Exception {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        RabbitConfig config = new RabbitConfig(
            "localhost",
            5672,
            "guest",
            "guest"
        );
        RabbitProducer producer = new RabbitProducer(config);

        Patient p = dao.insert(patient);
        producer.send("commandes", String.valueOf(p.getId()));

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
    }

    @UrlMapping(path = "/patient", methode = "GET")
    public ModelAndView afficherPatient(Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        List<Patient> patient = dao.findAll(Patient.class);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", patient);
        return modelAndView;
    }

    @UrlMapping(path = "/patient/delete", methode = "GET")
    @ToJson
    @Roles({"admin"})
    public ModelAndView supprimerPatient(@Param("id") int id, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        Patient patient = dao.findById(Patient.class, id);
        if (patient != null) {
            dao.delete(patient);
        }

        ModelAndView modelAndView = new ModelAndView();
        
        modelAndView.setAttribute("message", "Patient supprimé avec succès.");
        return modelAndView;
    }

    @UrlMapping(path = "/patient/edit", methode = "GET")
    public ModelAndView modifierPatient(@Param("id") int id, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        Patient patient = dao.findById(Patient.class, id);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patientEdit");
        modelAndView.setAttribute("patient", patient);
        return modelAndView;
    }

    @UrlMapping(path = "/patient/update", methode = "POST")
    public ModelAndView modifierPatient(Patient patient, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        dao.update(patient);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
    }

    @UrlMapping(path = "/patient/fiche", methode = "GET")
    public ModelAndView afficherFichePatient(@Param("id") int patientId, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        Patient patient = dao.findById(Patient.class, patientId);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient-fiche");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("consultations", dao.findAllByField(Consultation.class, "patientId", patientId));
        return modelAndView;
    }

    @UrlMapping(path = "/patient/qr", methode = "GET")
    @ToJson
    public List<Patient> patients(){
        return dao.findAll(Patient.class);
    }

    private boolean estConnecte(Mysession session) {
        return session != null && session.get("0") != null;
    }

    private ModelAndView loginRequired() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("login");
        modelAndView.setAttribute("erreur", "Connectez-vous pour accéder à cette page.");
        return modelAndView;
    }
}
