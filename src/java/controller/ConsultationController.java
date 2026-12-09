package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Consultation;
import model.Etablissement;
import model.Medicin;
import model.Medicament;
import model.Ordonnance;
import model.OrdonnanceFll;
import model.ParamConsultation;
import model.ParamConsultationFll;
import model.Parametre;
import model.Patient;
import util.Mysession;
import view.ModelAndView;
import java.util.List;

@Controller
public class ConsultationController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/consultation/ajouter", methode = "GET")
    public ModelAndView nouvelle(@Param("patientId") int patientId, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }

        Patient patient = dao.findById(Patient.class, patientId);
        if (patient == null) {
            return patients();
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("consultation/ajouter");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("medecins", dao.findAll(Medicin.class));
        modelAndView.setAttribute("etablissements", dao.findAll(Etablissement.class));
        return modelAndView;
    }

    @UrlMapping(path = "/consultation/ajouter", methode = "POST")
    public ModelAndView ajouter(Consultation consultation, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        if (dao.findById(Patient.class, consultation.getPatientId()) == null
                || dao.findById(Medicin.class, consultation.getMedicinId()) == null
                || dao.findById(Etablissement.class, consultation.getEtablissementId()) == null) {
            ModelAndView modelAndView = nouvelle(consultation.getPatientId(), session);
            modelAndView.setAttribute("erreur", "Choisissez un patient, un médecin et un établissement valides.");
            return modelAndView;
        }

        dao.insert(consultation);
        ParamConsultation paramConsultation = new ParamConsultation();
        paramConsultation.setConsultationId(consultation.getId());
        dao.insert(paramConsultation);
        return fiche(consultation.getId());
    }

    @UrlMapping(path = "/consultation/fiche", methode = "GET")
    public ModelAndView afficher(@Param("id") int id, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        return fiche(id);
    }

    @UrlMapping(path = "/consultation/parametre/ajouter", methode = "POST")
    public ModelAndView ajouterParametre(@Param("consultationId") int consultationId,
            ParamConsultationFll parametre, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        Consultation consultation = dao.findById(Consultation.class, consultationId);
        if (consultation == null || dao.findById(Parametre.class, parametre.getParametreId()) == null) {
            return fiche(consultationId);
        }

        ParamConsultation parent = dao.find(ParamConsultation.class,
                List.of("consultationId"), List.of(consultationId));
        if (parent == null) {
            parent = new ParamConsultation();
            parent.setConsultationId(consultationId);
            parent = dao.insert(parent);
        }
        parametre.setParamConsultationsId(parent.getId());
        dao.insert(parametre);
        return fiche(consultationId);
    }

    @UrlMapping(path = "/consultation/ordonnance/ajouter", methode = "POST")
    public ModelAndView ajouterOrdonnance(@Param("consultationId") int consultationId,
            OrdonnanceFll ligne, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        Consultation consultation = dao.findById(Consultation.class, consultationId);
        if (consultation == null || dao.findById(Medicament.class, ligne.getMedicamentId()) == null) {
            return fiche(consultationId);
        }

        Ordonnance ordonnance = dao.find(Ordonnance.class,
                List.of("consultationId"), List.of(consultationId));
        if (ordonnance == null) {
            ordonnance = new Ordonnance();
            ordonnance.setConsultationId(consultationId);
            ordonnance = dao.insert(ordonnance);
        }
        ligne.setOrdonnanceId(ordonnance.getId());
        dao.insert(ligne);
        return fiche(consultationId);
    }

    private ModelAndView fiche(int id) {
        Consultation consultation = dao.findById(Consultation.class, id);
        if (consultation == null) {
            return patients();
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("consultation/fiche");
        modelAndView.setAttribute("consultation", consultation);
        modelAndView.setAttribute("patient", dao.findById(Patient.class, consultation.getPatientId()));
        modelAndView.setAttribute("medecin", dao.findById(Medicin.class, consultation.getMedicinId()));
        modelAndView.setAttribute("etablissement", dao.findById(Etablissement.class, consultation.getEtablissementId()));
        modelAndView.setAttribute("parametres", dao.findAll(Parametre.class));
        modelAndView.setAttribute("medicaments", dao.findAll(Medicament.class));

        ParamConsultation parent = dao.find(ParamConsultation.class,
                List.of("consultationId"), List.of(id));
        List<ParamConsultationFll> valeurs = parent == null
                ? List.of()
                : dao.findAllByField(ParamConsultationFll.class, "paramConsultationsId", parent.getId());
        modelAndView.setAttribute("valeursParametres", valeurs);

        Ordonnance ordonnance = dao.find(Ordonnance.class,
                List.of("consultationId"), List.of(id));
        modelAndView.setAttribute("ordonnance", ordonnance);
        modelAndView.setAttribute("lignesOrdonnance", ordonnance == null
                ? List.of()
                : dao.findAllByField(OrdonnanceFll.class, "ordonnanceId", ordonnance.getId()));
        return modelAndView;
    }

    private ModelAndView patients() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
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