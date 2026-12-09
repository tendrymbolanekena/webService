package controller;

import annotation.Controller;
import annotation.Auth;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Etablissement;
import model.Medicament;
import model.Parametre;
import view.ModelAndView;

@Controller
public class ReferenceController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/references", methode = "GET")
    @Auth
    public ModelAndView afficher() {
        return page(null);
    }

    @UrlMapping(path = "/etablissement/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterEtablissement(Etablissement etablissement) {
        dao.insert(etablissement);
        return page("Établissement ajouté.");
    }

    @Auth
    @UrlMapping(path = "/parametre/ajouter", methode = "POST")
    public ModelAndView ajouterParametre(Parametre parametre) {
        dao.insert(parametre);
        return page("Paramètre ajouté.");
    }

    @UrlMapping(path = "/medicament/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterMedicament(Medicament medicament) {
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

}