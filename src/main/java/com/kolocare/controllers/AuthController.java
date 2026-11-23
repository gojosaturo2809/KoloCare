package com.kolocare.controllers;

import com.kolocare.models.User;
import com.kolocare.models.Patient;
import com.kolocare.services.AuthenticationService;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.session.MySession;
import mg.itu.rohymvc.vue.ModelAndView;
import org.springframework.context.ApplicationContext;

@Controller
public class AuthController {
    @UrlMapping(url = "/login", method = "GET")
    public ModelAndView loginPage() {
        return new ModelAndView("auth/login");
    }

    @UrlMapping(url = "/login", method = "POST")
    public ModelAndView login(ApplicationContext context, String username, String password,
                              MySession session) {
        AuthenticationService service = context.getBean(AuthenticationService.class);
        try {
            User user = service.login(username, password);
            session.setAttribute("user", user.getId());
            session.setAttribute("role", user.getRole());
            ModelAndView view = new ModelAndView(
                    "admin".equals(user.getRole())
                            ? "admin/dashboard"
                            : "patient/dashboard");
            view.setAttribute("success", "Connexion reussie");
            return view;
        } catch (IllegalArgumentException exception) {
            ModelAndView view = new ModelAndView("auth/login");
            view.setAttribute("error", exception.getMessage());
            return view;
        }
    }

    @UrlMapping(url = "/register", method = "GET")
    public ModelAndView registerPage() {
        return new ModelAndView("auth/register");
    }

    @UrlMapping(url = "/register", method = "POST")
    public ModelAndView register(ApplicationContext context, User user, Patient patient,
                                  String confirmPassword) {
        AuthenticationService service = context.getBean(AuthenticationService.class);
        try {
            if (confirmPassword == null || !confirmPassword.equals(user.getPassword())) {
                throw new IllegalArgumentException("Les mots de passe ne correspondent pas");
            }
            service.registerPatient(user, patient);
            ModelAndView view = new ModelAndView("auth/login");
            view.setAttribute("success", "Compte cree avec succes");
            return view;
        } catch (IllegalArgumentException exception) {
            ModelAndView view = new ModelAndView("auth/register");
            view.setAttribute("error", exception.getMessage());
            return view;
        }
    }

    @UrlMapping(url = "/logout", method = "GET")
    public ModelAndView logout(MySession session) {
        session.removeAttribute("user");
        session.removeAttribute("role");
        return new ModelAndView("redirect:/login");
    }
}
