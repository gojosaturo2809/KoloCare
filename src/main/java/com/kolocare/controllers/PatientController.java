package com.kolocare.controllers;

import com.kolocare.models.Patient;
import com.kolocare.repository.PatientRepository;
import com.kolocare.services.PatientService;
import com.kolocare.services.PatientFicheApiService;

import mg.itu.rohymvc.annotation.Api;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.Role;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.session.MySession;
import mg.itu.rohymvc.vue.ModelAndView;
import org.springframework.context.ApplicationContext;

@Controller
public class PatientController {
    
    @UrlMapping(url = "/patients", method = "GET")
    public ModelAndView list(ApplicationContext context) {
        PatientService service = context.getBean(PatientService.class);
        ModelAndView view = new ModelAndView("patients/list");
        view.setAttribute("patients", service.findAll());
        return view;
    }
  

    @Role(nom = "admin")
    @UrlMapping(url = "/patients/new", method = "GET")
    public ModelAndView createPage() {
        ModelAndView view = new ModelAndView("patients/form");
        view.setAttribute("patient", new Patient());
        view.setAttribute("action", "/patients/save");
        return view;
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/patients/save", method = "POST")
    public ModelAndView create(ApplicationContext context, Patient patient) {
        PatientService service = context.getBean(PatientService.class);
        try {
            service.create(patient);
            return list(context);
        } catch (IllegalArgumentException exception) {
            ModelAndView view = new ModelAndView("patients/form");
            view.setAttribute("patient", patient);
            view.setAttribute("action", "/patients/save");
            view.setAttribute("error", exception.getMessage());
            return view;
        }
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/patients/edit", method = "GET")
    public ModelAndView editPage(ApplicationContext context, long id) {
        PatientService service = context.getBean(PatientService.class);
        ModelAndView view = new ModelAndView("patients/form");
        view.setAttribute("patient", service.findById(id));
        view.setAttribute("action", "/patients/update");
        return view;
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/patients/update", method = "POST")
    public ModelAndView update(ApplicationContext context, Patient patient) {
        PatientService service = context.getBean(PatientService.class);
        try {
            service.update(patient);
            return list(context);
        } catch (IllegalArgumentException exception) {
            ModelAndView view = new ModelAndView("patients/form");
            view.setAttribute("patient", patient);
            view.setAttribute("action", "/patients/update");
            view.setAttribute("error", exception.getMessage());
            return view;
        }
    }

    @Role(nom = "admin")
    @UrlMapping(url = "/patients/delete", method = "GET")
    public ModelAndView delete(ApplicationContext context, long id) {
        context.getBean(PatientService.class).delete(id);
        return list(context);
    }
      @Api 
    @UrlMapping(url = "/api/patients", method = "GET")
    public ModelAndView listApi(ApplicationContext context) {
        PatientService service = context.getBean(PatientService.class);
        ModelAndView view = new ModelAndView("patients/list");
        view.setAttribute("patients", service.findAll());
        return view;
    }

    @Api
    @UrlMapping(url = "/api/patient", method = "GET")
    public ModelAndView getById(ApplicationContext context, Long id) {
        ModelAndView view = new ModelAndView("api/patient");
        if (id == null || id <= 0) {
            view.setAttribute("json", "{\"error\":\"L'identifiant patient est obligatoire\"}");
        } else {
            view.setAttribute("json", context.getBean(PatientFicheApiService.class).findByIdAsJson(id));
        }
        return view;
    }

    @Api 
    @UrlMapping(url = "/api/patient/fiche", method = "GET")
    public ModelAndView patientFiche(ApplicationContext context, MySession session) {
        PatientRepository patientRepository =
                context.getBean(PatientRepository.class);
        Long userId = (Long) session.getAttribute("user");
        Patient patient = userId == null
                ? null
                : patientRepository.findByUserId(userId).orElse(null);

        ModelAndView view = new ModelAndView("patient/fiche");
        view.setAttribute("patient", patient);
        return view;
    }
}
