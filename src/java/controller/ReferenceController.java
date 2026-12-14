package controller;

import annotation.Controller;
import annotation.Auth;
import annotation.UrlMapping;
import model.Etablissement;
import model.Medicament;
import model.Parametre;
import view.ModelAndView;
import service.ReferenceService;

@Controller
public class ReferenceController {
    private final ReferenceService service = new ReferenceService();

    @UrlMapping(path = "/references", methode = "GET")
    @Auth
    public ModelAndView afficher() {
        return page(null);
    }

    @UrlMapping(path = "/etablissement/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterEtablissement(Etablissement etablissement) {
        service.ajouter(etablissement);
        return page("Établissement ajouté.");
    }

    @Auth
    @UrlMapping(path = "/parametre/ajouter", methode = "POST")
    public ModelAndView ajouterParametre(Parametre parametre) {
        service.ajouter(parametre);
        return page("Paramètre ajouté.");
    }

    @UrlMapping(path = "/medicament/ajouter", methode = "POST")
    @Auth
    public ModelAndView ajouterMedicament(Medicament medicament) {
        service.ajouter(medicament);
        return page("Médicament ajouté.");
    }

    private ModelAndView page(String message) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("references");
        modelAndView.setAttribute("etablissements", service.etablissements());
        modelAndView.setAttribute("parametres", service.parametres());
        modelAndView.setAttribute("medicaments", service.medicaments());
        modelAndView.setAttribute("message", message);
        return modelAndView;
    }

}
