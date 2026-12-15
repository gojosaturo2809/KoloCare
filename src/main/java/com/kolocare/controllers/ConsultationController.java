package com.kolocare.controllers;

import com.kolocare.models.Consultation;
import com.kolocare.services.ConsultationService;
import com.kolocare.services.PatientService;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.Role;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.vue.ModelAndView;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;

@Controller
public class ConsultationController {
    @Role(nom = "admin")
    @UrlMapping(url = "/consultations", method = "GET")
    public ModelAndView list(ApplicationContext context) {
        ModelAndView view = new ModelAndView("consultations/list");
        view.setAttribute("consultations", context.getBean(ConsultationService.class).findAll());
        return view;
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/consultations/new", method = "GET")
    public ModelAndView createPage(ApplicationContext context) {
        return form(context, new Consultation(), null);
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/consultations/save", method = "POST")
    public ModelAndView create(ApplicationContext context, Consultation consultation,
                               Long[] parametreIds, String[] valeursNumeriques,
                               String[] valeursTextes, String[] commentaires,
                               Long[] medicamentIds, String[] dosages, String[] doses,
                               String[] unitesDoses, String[] frequences, String[] durees,
                               String[] unitesDurees, String[] quantites, String[] voies,
                               String[] moments, String[] instructions,
                               LocalDate dateValidite, String ordonnanceObservations) {
        try {
            context.getBean(ConsultationService.class).create(consultation,
                    parametreIds, valeursNumeriques, valeursTextes, commentaires,
                    medicamentIds, dosages, doses, unitesDoses, frequences, durees,
                    unitesDurees, quantites, voies, moments, instructions,
                    dateValidite, ordonnanceObservations);
            return list(context);
        } catch (IllegalArgumentException exception) {
            return form(context, consultation, exception.getMessage());
        }
    }

    private ModelAndView form(ApplicationContext context, Consultation consultation, String error) {
        ConsultationService service = context.getBean(ConsultationService.class);
        ModelAndView view = new ModelAndView("consultations/form");
        view.setAttribute("consultation", consultation);
        view.setAttribute("patients", context.getBean(PatientService.class).findAll());
        view.setAttribute("medecins", service.activeMedecins());
        view.setAttribute("etablissements", service.activeEtablissements());
        view.setAttribute("parametres", service.activeParametres());
        view.setAttribute("medicaments", service.activeMedicaments());
        if (error != null) view.setAttribute("error", error);
        return view;
    }
}
