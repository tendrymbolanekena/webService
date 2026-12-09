package controller;

import annotation.Controller;
import annotation.Auth;
import annotation.Param;
import annotation.ToJson;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Consultation;
import model.Patient;
import model.Sexe;
import view.ModelAndView;
import java.util.List;
import annotation.Roles;
import javarabbit.*;

@Controller
public class PatientController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/inscription/patient", methode = "POST")
    @Auth
    public ModelAndView inscrirePatient(Patient patient, @Param("sexeId") int sexeId) throws Exception {
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        if (sexe == null) {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("inscription");
            modelAndView.setAttribute("erreur", "Choisissez un sexe valide.");
            return modelAndView;
        }
        patient.setSexe(sexe);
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
    @Auth
    public ModelAndView afficherPatient() {
        List<Patient> patient = dao.findAll(Patient.class);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", patient);
        return modelAndView;
    }

    @UrlMapping(path = "/patient/delete", methode = "GET")
    @Auth
    @ToJson
    @Roles({"admin"})
    public ModelAndView supprimerPatient(@Param("id") int id) {
        Patient patient = dao.findById(Patient.class, id);
        if (patient != null) {
            dao.delete(patient);
        }

        ModelAndView modelAndView = new ModelAndView();
        
        modelAndView.setAttribute("message", "Patient supprimé avec succès.");
        return modelAndView;
    }

    @UrlMapping(path = "/patient/edit", methode = "GET")
    @Auth
    public ModelAndView modifierPatient(@Param("id") int id) {
        Patient patient = dao.findById(Patient.class, id);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patientEdit");
        modelAndView.setAttribute("patient", patient);
        return modelAndView;
    }

    @UrlMapping(path = "/patient/update", methode = "POST")
    @Auth
    public ModelAndView modifierPatient(Patient patient, @Param("sexeId") int sexeId) {
        Sexe sexe = dao.findById(Sexe.class, sexeId);
        if (sexe == null) {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("patient/patientEdit");
            modelAndView.setAttribute("patient", patient);
            modelAndView.setAttribute("erreur", "Choisissez un sexe valide.");
            return modelAndView;
        }
        patient.setSexe(sexe);
        dao.update(patient);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
    }

    @UrlMapping(path = "/patient/fiche", methode = "GET")
    @Auth
    public ModelAndView afficherFichePatient(@Param("id") int patientId) {
        Patient patient = dao.findById(Patient.class, patientId);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient-fiche");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("consultations", dao.findAllByField(Consultation.class, "patientId", patientId));
        return modelAndView;
    }

    @UrlMapping(path = "/patient/qr", methode = "GET")
    @Auth
    @ToJson
    public List<Patient> patients(){
        return dao.findAll(Patient.class);
    }

    @UrlMapping(path = "/patient/ficheComplete", methode = "GET")
    @Auth
    @ToJson
    public ModelAndView fichePatientCpl(@Param("id") int patientId) {
        Patient patient = dao.findById(Patient.class, patientId);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient-fiche");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("consultations", dao.findAllByField(Consultation.class, "patientId", patientId));
        return modelAndView;
    }
}
