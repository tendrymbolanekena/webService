package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Users;
import view.ModelAndView;
import java.util.List;

@Controller
public class AccountController {
    private final InsertionDao dao = new InsertionDao();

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

        if (dao.find(Users.class, List.of("email"), List.of(email)) != null) {
            modelAndView.setViewName("compte-inscription");
            modelAndView.setAttribute("erreur", "Cette adresse courriel est déjà utilisée.");
            return modelAndView;
        }

        Users user = new Users();
        user.setEmail(email);
        user.setMdp(mdp);
        dao.insert(user);

        modelAndView.setViewName("login");
        modelAndView.setAttribute("message", "Compte créé. Vous pouvez maintenant vous connecter.");
        return modelAndView;
    }
}