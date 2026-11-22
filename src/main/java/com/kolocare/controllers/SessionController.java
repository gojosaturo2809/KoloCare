package com.kolocare.controllers;

import mg.itu.rohymvc.annotation.Api;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.session.MySession;
import mg.itu.rohymvc.vue.ModelAndView;

@Controller
public class SessionController {
  @Api 
    @UrlMapping(url = "/session-test", method = "GET")
    public ModelAndView tester(MySession session) {
     ModelAndView modelAndView = new ModelAndView("sessionTest");
        Integer compteur =
            (Integer) session.getAttribute("compteur");

        if (compteur == null) {
            compteur = 0;
        }

        compteur++;

        session.setAttribute("compteur", compteur);
        modelAndView.setAttribute("compteur", compteur);

        return modelAndView;
    }
}