package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import dao.InsertionDao;
import model.Patient;
import model.Users;
import util.Mysession;
import view.ModelAndView;
import java.util.List;
@Controller
public class LoginController {
    private final InsertionDao dao = new InsertionDao();

    @UrlMapping(path = "/login", methode = "POST")
    public ModelAndView login(@Param("email") String email, @Param("mdp") String password, Mysession session) {
        ModelAndView modelAndView = new ModelAndView();
        Users user = dao.find(Users.class, List.of("email", "mdp"), List.of(email, password));
        if (user == null) {
            modelAndView.setViewName("login");
            modelAndView.setAttribute("erreur", "Email ou mot de passe incorrect.");
            return modelAndView;
        }

        session.add("0", user.getEmail());
        session.add("1", "admin");
        modelAndView.setViewName("patient/patient");
        modelAndView.setAttribute("patient", dao.findAll(Patient.class));
        return modelAndView;
    }
}
