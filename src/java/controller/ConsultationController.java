package controller;

import annotation.Controller;
import annotation.Auth;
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
import view.ModelAndView;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
public class ConsultationController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/consultation/ajouter", methode = "GET")
    @Auth
    public ModelAndView nouvelle(@Param("patientId") int patientId) {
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
    @Auth
    public ModelAndView ajouter(Consultation consultation) {
        if (consultation == null || consultation.getPatientId() == null
                || consultation.getMedicinId() == null || consultation.getEtablissementId() == null) {
            ModelAndView modelAndView = patients();
            modelAndView.setAttribute("erreur", "Sélectionnez un patient, un médecin et un établissement.");
            return modelAndView;
        }
        Patient patient = dao.findById(Patient.class, consultation.getPatientId());
        Medicin medicin = dao.findById(Medicin.class, consultation.getMedicinId());
        Etablissement etablissement = dao.findById(Etablissement.class, consultation.getEtablissementId());
        if (patient == null || medicin == null || etablissement == null) {
            ModelAndView modelAndView = nouvelle(consultation.getPatientId());
            modelAndView.setAttribute("erreur", "Choisissez un patient, un médecin et un établissement valides.");
            return modelAndView;
        }

        dao.insert(consultation);
        ParamConsultation paramConsultation = new ParamConsultation();
        paramConsultation.setConsultation(consultation);
        dao.insert(paramConsultation);
        return fiche(consultation.getId());
    }

    @UrlMapping(path = "/consultation/fiche", methode = "GET")
    @Auth
    public ModelAndView afficher(@Param("id") int id) {
        return fiche(id);
    }

    @UrlMapping(path = "/consultation/parametre/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterParametre(@Param("consultationId") int consultationId,
            @Param("parametreId") int parametreId, @Param("valeur") String valeurSaisie) {
        BigDecimal valeur;
        try {
            valeur = new BigDecimal(valeurSaisie);
        } catch (NumberFormatException | NullPointerException exception) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "Entrez une valeur numérique valide pour le paramètre.");
            return modelAndView;
        }
        if (consultationId <= 0 || parametreId <= 0) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "Sélectionnez une consultation et un paramètre valides.");
            return modelAndView;
        }

        Consultation consultation = dao.findById(Consultation.class, consultationId);
        Parametre parametreRef = dao.findById(Parametre.class, parametreId);
        if (consultation == null || parametreRef == null) {
            return fiche(consultationId);
        }

        List<ParamConsultation> parents = dao.findAllByField(ParamConsultation.class, "consultation.id", consultationId);
        ParamConsultation parent = parents.isEmpty() ? null : parents.get(0);
        if (parent == null) {
            parent = new ParamConsultation();
            parent.setConsultation(consultation);
            parent = dao.insert(parent);
        }
        ParamConsultationFll parametre = new ParamConsultationFll();
        parametre.setParamConsultation(parent);
        parametre.setParametre(parametreRef);
        parametre.setValeur(valeur);
        dao.insert(parametre);
        return fiche(consultationId);
    }

    @UrlMapping(path = "/consultation/ordonnance/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterOrdonnance(@Param("consultationId") int consultationId,
            @Param("medicamentId") int medicamentId, @Param("quantite") int quantite,
            @Param("posologie") String posologie, @Param("dateDebut") String dateDebutSaisie,
            @Param("dateFin") String dateFinSaisie) {

        if (consultationId <= 0 || medicamentId <= 0 || quantite <= 0
                || posologie == null || posologie.isBlank()
                || dateDebutSaisie == null || dateDebutSaisie.isBlank()
                || dateFinSaisie == null || dateFinSaisie.isBlank()) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "Remplissez tous les champs de l’ordonnance.");
            return modelAndView;
        }

        LocalDate dateDebut;
        LocalDate dateFin;
        try {
            dateDebut = LocalDate.parse(dateDebutSaisie);
            dateFin = LocalDate.parse(dateFinSaisie);
        } catch (DateTimeParseException exception) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "Les dates de l’ordonnance doivent être valides.");
            return modelAndView;
        }

        OrdonnanceFll ligne = new OrdonnanceFll();
        ligne.setMedicamentId(medicamentId);
        ligne.setQuantite(quantite);
        ligne.setPosologie(posologie);
        ligne.setDateDebut(dateDebut);
        ligne.setDateFin(dateFin);
        ligne.setOrdonnanceId(null);

        Consultation consultation = dao.findById(Consultation.class, consultationId);
        Medicament medicament = dao.findById(Medicament.class, ligne.getMedicamentId());
        if (consultation == null || medicament == null) {
            return fiche(consultationId);
        }

        List<Ordonnance> ordonnances = dao.findAllByField(Ordonnance.class, "consultation.id", consultationId);
        Ordonnance ordonnance = ordonnances.isEmpty() ? null : ordonnances.get(0);
        if (ordonnance == null) {
            ordonnance = new Ordonnance();
            ordonnance.setConsultation(consultation);
            ordonnance = dao.insert(ordonnance);
        }
        ligne.setOrdonnance(ordonnance);
        ligne.setMedicament(medicament);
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

        List<ParamConsultation> parents = dao.findAllByField(ParamConsultation.class, "consultation.id", id);
        ParamConsultation parent = parents.isEmpty() ? null : parents.get(0);
        List<ParamConsultationFll> valeurs = parent == null
                ? List.of()
            : dao.findAllByField(ParamConsultationFll.class, "paramConsultation.id", parent.getId());
        modelAndView.setAttribute("valeursParametres", valeurs);

        List<Ordonnance> ordonnances = dao.findAllByField(Ordonnance.class, "consultation.id", id);
        Ordonnance ordonnance = ordonnances.isEmpty() ? null : ordonnances.get(0);
        modelAndView.setAttribute("ordonnance", ordonnance);
        modelAndView.setAttribute("lignesOrdonnance", ordonnance == null
                ? List.of()
                : dao.findAllByField(OrdonnanceFll.class, "ordonnance.id", ordonnance.getId()));
        return modelAndView;
    }

    private ModelAndView patients() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
    }

}