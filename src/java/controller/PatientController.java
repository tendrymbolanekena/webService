package controller;

import annotation.Controller;
import annotation.Auth;
import annotation.Param;
import annotation.ToJson;
import annotation.UrlMapping;
import model.Patient;
import service.PatientService;
import view.ModelAndView;
import java.util.List;
import annotation.Roles;

@Controller
public class PatientController {
    private final PatientService service = new PatientService();

    @UrlMapping(path = "/inscription/patient", methode = "POST")
    @Auth
    public ModelAndView inscrirePatient(Patient patient, @Param("sexeId") int sexeId) throws Exception {
        Patient p = service.inscrire(patient, sexeId);
        if (p == null) {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("inscription");
            modelAndView.setAttribute("erreur", "Vérifiez les informations saisies et choisissez un sexe valide.");
            return modelAndView;
        }
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", service.lister());
        return modelAndView;
    }

    @UrlMapping(path = "/patient", methode = "GET")
    @Auth
    public ModelAndView afficherPatient() {
        List<Patient> patient = service.lister();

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
        service.supprimer(id);

        ModelAndView modelAndView = new ModelAndView();
        
        modelAndView.setAttribute("message", "Patient supprimé avec succès.");
        return modelAndView;
    }

    @UrlMapping(path = "/patient/edit", methode = "GET")
    @Auth
    public ModelAndView modifierPatient(@Param("id") int id) {
        Patient patient = service.trouver(id);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patientEdit");
        modelAndView.setAttribute("patient", patient);
        return modelAndView;
    }

    @UrlMapping(path = "/patient/update", methode = "POST")
    @Auth
    public ModelAndView modifierPatient(Patient patient, @Param("sexeId") int sexeId) {
        if (!service.modifier(patient, sexeId)) {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("patient/patientEdit");
            modelAndView.setAttribute("patient", patient);
            modelAndView.setAttribute("erreur", "Vérifiez les informations saisies et choisissez un sexe valide.");
            return modelAndView;
        }
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", service.lister());
        return modelAndView;
    }

    @UrlMapping(path = "/patient/fiche", methode = "GET")
    @Auth
    public ModelAndView afficherFichePatient(@Param("id") int patientId) {
        Patient patient = service.trouver(patientId);

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient-fiche");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("consultations", service.consultations(patientId));
        return modelAndView;
    }

    @UrlMapping(path = "/patient/qr", methode = "GET")
    @Auth
    @ToJson
    public List<Patient> patients(){
        return service.lister();
    }

    @UrlMapping(path = "/patient/ficheComplete", methode = "GET")
    @Auth
    @ToJson
    public ModelAndView fichePatientCpl(@Param("id") int patientId) {
        Patient patient = service.trouver(patientId);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient-fiche");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("consultations", service.consultations(patientId));
        return modelAndView;
    }
}
