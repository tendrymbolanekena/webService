package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import service.AccountService;
import view.ModelAndView;

@Controller
public class AccountController {
    private final AccountService service = new AccountService();

    @UrlMapping(path = "/compte/inscription", methode = "GET")
    public ModelAndView inscription() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("compte-inscription");
        return modelAndView;
    }

    @UrlMapping(path = "/compte/inscription", methode = "POST")
    public ModelAndView creerCompte(@Param("email") String email, @Param("mdp") String mdp) {
        ModelAndView modelAndView = new ModelAndView();
        if (email == null || email.isBlank() || mdp == null || mdp.isBlank()) {
            modelAndView.setViewName("compte-inscription");
            modelAndView.setAttribute("erreur", "Tous les champs sont obligatoires.");
            return modelAndView;
        }

        if (service.emailExiste(email)) {
            modelAndView.setViewName("compte-inscription");
            modelAndView.setAttribute("erreur", "Cette adresse courriel est déjà utilisée.");
            return modelAndView;
        }

        service.creer(email, mdp);

        modelAndView.setViewName("login");
        modelAndView.setAttribute("message", "Compte créé. Vous pouvez maintenant vous connecter.");
        return modelAndView;
    }
}
