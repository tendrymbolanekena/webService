package controller;

import annotation.Controller;
import annotation.Auth;
import annotation.Param;
import annotation.UrlMapping;
import service.ConsultationService;
import model.Consultation;
import model.Etablissement;
import model.Medicin;
import model.Patient;
import view.ModelAndView;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Controller
public class ConsultationController {
    private final ConsultationService service = new ConsultationService();

    @UrlMapping(path = "/consultation/ajouter", methode = "GET")
    @Auth
    public ModelAndView nouvelle(@Param("patientId") int patientId) {
        Patient patient = service.patient(patientId);
        if (patient == null) {
            return patients();
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("consultation/ajouter");
        modelAndView.setAttribute("patient", patient);
        modelAndView.setAttribute("medecins", service.medecins());
        modelAndView.setAttribute("etablissements", service.etablissements());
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
        Patient patient = service.patient(consultation.getPatientId());
        Medicin medicin = service.medecin(consultation.getMedicinId());
        Etablissement etablissement = service.etablissement(consultation.getEtablissementId());
        if (patient == null || medicin == null || etablissement == null) {
            ModelAndView modelAndView = nouvelle(consultation.getPatientId());
            modelAndView.setAttribute("erreur", "Choisissez un patient, un médecin et un établissement valides.");
            return modelAndView;
        }

        service.creer(consultation);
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

        Consultation consultation = service.consultation(consultationId);
        model.Parametre parametreRef = service.parametre(parametreId);
        if (consultation == null || parametreRef == null) {
            return fiche(consultationId);
        }

        service.ajouterParametre(consultationId, parametreId, valeur);
        return fiche(consultationId);
    }

    @UrlMapping(path = "/consultation/ordonnance/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterOrdonnance(@Param("consultationId") int consultationId,
            @Param("medicamentId") int medicamentId, @Param("quantite") int quantite,
            @Param("posologie") String posologie, @Param("dateDebut") String dateDebutSaisie,
            @Param("duree") int duree, @Param("uniteDuree") String uniteDuree) {

        if (consultationId <= 0 || medicamentId <= 0 || quantite <= 0
                || posologie == null || posologie.isBlank()
                || dateDebutSaisie == null || dateDebutSaisie.isBlank() || duree <= 0
                || uniteDuree == null
                || !java.util.Set.of("JOUR", "SEMAINE", "MOIS", "ANNEE").contains(uniteDuree)) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "Remplissez tous les champs de l’ordonnance.");
            return modelAndView;
        }

        LocalDate dateDebut;
        try {
            dateDebut = LocalDate.parse(dateDebutSaisie);
        } catch (DateTimeParseException exception) {
            ModelAndView modelAndView = fiche(consultationId);
            modelAndView.setAttribute("erreur", "La date de début de l’ordonnance doit être valide.");
            return modelAndView;
        }

        Consultation consultation = service.consultation(consultationId);
        model.Medicament medicament = service.medicament(medicamentId);
        if (consultation == null || medicament == null) {
            return fiche(consultationId);
        }

        service.ajouterOrdonnance(consultationId, medicamentId, quantite, posologie,
                dateDebut, duree, uniteDuree);
        return fiche(consultationId);
    }

    private ModelAndView fiche(int id) {
        Consultation consultation = service.consultation(id);
        if (consultation == null) {
            return patients();
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("consultation/fiche");
        modelAndView.setAttribute("consultation", consultation);
        modelAndView.setAttribute("patient", service.patient(consultation.getPatientId()));
        modelAndView.setAttribute("medecin", service.medecin(consultation.getMedicinId()));
        modelAndView.setAttribute("etablissement", service.etablissement(consultation.getEtablissementId()));
        modelAndView.setAttribute("parametres", service.parametres());
        modelAndView.setAttribute("medicaments", service.medicaments());
        modelAndView.setAttribute("valeursParametres", service.valeursParametres(id));
        modelAndView.setAttribute("ordonnance", service.ordonnance(id));
        modelAndView.setAttribute("lignesOrdonnance", service.lignesOrdonnance(id));
        return modelAndView;
    }

    private ModelAndView patients() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", service.patients());
        return modelAndView;
    }

}
