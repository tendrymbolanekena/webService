package controller;

import annotation.Controller;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Etablissement;
import model.Medicament;
import model.Parametre;
import util.Mysession;
import view.ModelAndView;

@Controller
public class ReferenceController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/references", methode = "GET")
    public ModelAndView afficher(Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        return page(null);
    }

    @UrlMapping(path = "/etablissement/ajouter", methode = "POST")
    public ModelAndView ajouterEtablissement(Etablissement etablissement, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        dao.insert(etablissement);
        return page("Établissement ajouté.");
    }

    @UrlMapping(path = "/parametre/ajouter", methode = "POST")
    public ModelAndView ajouterParametre(Parametre parametre, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        dao.insert(parametre);
        return page("Paramètre ajouté.");
    }

    @UrlMapping(path = "/medicament/ajouter", methode = "POST")
    public ModelAndView ajouterMedicament(Medicament medicament, Mysession session) {
        if (!estConnecte(session)) {
            return loginRequired();
        }
        dao.insert(medicament);
        return page("Médicament ajouté.");
    }

    private ModelAndView page(String message) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("references");
        modelAndView.setAttribute("etablissements", dao.findAll(Etablissement.class));
        modelAndView.setAttribute("parametres", dao.findAll(Parametre.class));
        modelAndView.setAttribute("medicaments", dao.findAll(Medicament.class));
        modelAndView.setAttribute("message", message);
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