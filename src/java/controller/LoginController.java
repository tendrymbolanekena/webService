package controller;

import annotation.Controller;
import annotation.Param;
import annotation.UrlMapping;
import model.Users;
import service.AccountService;
import service.PatientService;
import util.Mysession;
import view.ModelAndView;
import service.ConsultationService;
import dto.ConsultationDto;
import annotation.ToJson;

import java.util.List;


@Controller
public class LoginController {
    private final AccountService service = new AccountService();
    private final ConsultationService patientService = new ConsultationService();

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

    @UrlMapping(path = "/cpl", methode = "GET")
    @ToJson
    public ConsultationDto getConsultation(@Param("id") int id) {
        return patientService.getConsultationDto(id);
    }

    @UrlMapping(path = "/cpl/all", methode = "GET")
    @ToJson
    public List<ConsultationDto> getAllConsultations(@Param("patientId") int patientId) {
        return patientService.getAllConsultationsDto(patientId);
    }

}
