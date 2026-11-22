package com.kolocare.controllers;



import org.springframework.context.ApplicationContext;

import com.kolocare.models.User;
import com.kolocare.services.AuthenticationService;

import mg.itu.rohymvc.annotation.Api;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.Role;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.session.MySession;
import mg.itu.rohymvc.vue.ModelAndView;



@Controller
public class UserController {

    @Role(nom="admin")
    @UrlMapping(url = "/users", method = "GET")
    public ModelAndView users(ApplicationContext context) {
        ModelAndView modelAndView = new ModelAndView("users");
        modelAndView.setAttribute("users", context.getBean(com.kolocare.repository.UserRepository.class).findAll());
        return modelAndView;
    }

    @Role(nom="admin")
    @Api
    @UrlMapping(url = "/users", method = "POST")
    public ModelAndView createUser(ApplicationContext context, User user) {
        AuthenticationService service = context.getBean(AuthenticationService.class);
        ModelAndView modelAndView = new ModelAndView("users");
        modelAndView.setAttribute("user", service.register(user));
        modelAndView.setAttribute("users", context.getBean(com.kolocare.repository.UserRepository.class).findAll());
        return modelAndView;
    }

    @Role(nom="admin")
    @UrlMapping(url = "/users/delete", method = "GET")
    public ModelAndView deleteUser(ApplicationContext context, long id) {
        com.kolocare.repository.UserRepository repository =
                context.getBean(com.kolocare.repository.UserRepository.class);
        repository.deleteById(id);
        ModelAndView modelAndView = new ModelAndView("users");
        modelAndView.setAttribute("users", repository.findAll());
        return modelAndView;
    }
}
