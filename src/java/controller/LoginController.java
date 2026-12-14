package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import model.Users;
import service.AccountService;
import service.PatientService;
import util.Mysession;
import view.ModelAndView;
@Controller
public class LoginController {
    private final AccountService service = new AccountService();

    @UrlMapping(path = "/login", methode = "POST")
    public ModelAndView login(@Param("email") String email, @Param("mdp") String password, Mysession session) {
        ModelAndView modelAndView = new ModelAndView();
        Users user = service.authentifier(email, password);
        if (user == null) {
            modelAndView.setViewName("login");
            modelAndView.setAttribute("erreur", "Email ou mot de passe incorrect.");
            return modelAndView;
        }

        session.add("0", user.getEmail());
        session.add("1", "admin");
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", new PatientService().lister());
        return modelAndView;
    }
}
