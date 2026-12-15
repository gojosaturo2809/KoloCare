package com.kolocare.controllers;

import com.kolocare.models.Patient;
import com.kolocare.repository.PatientRepository;
import com.kolocare.repository.ConsultationRepository;
import com.kolocare.repository.UserRepository;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.Role;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.session.MySession;
import mg.itu.rohymvc.vue.ModelAndView;
import org.springframework.context.ApplicationContext;

@Controller
public class DashboardController {
    @Role(nom = "admin")
    @UrlMapping(url = "/admin/dashboard", method = "GET")
    public ModelAndView adminDashboard(ApplicationContext context) {
        PatientRepository patientRepository =
                context.getBean(PatientRepository.class);
        UserRepository userRepository =
                context.getBean(UserRepository.class);

        ModelAndView view = new ModelAndView("admin/dashboard");
        view.setAttribute("patientCount", patientRepository.count());
        view.setAttribute("userCount", userRepository.count());
        view.setAttribute("patients", patientRepository.findAll());
        return view;
    }

    @Role(nom = "patient")
    @UrlMapping(url = "/patient/dashboard", method = "GET")
    public ModelAndView patientDashboard(ApplicationContext context, MySession session) {
        PatientRepository patientRepository =
                context.getBean(PatientRepository.class);
        Long userId = (Long) session.getAttribute("user");
        Patient patient = userId == null
                ? null
                : patientRepository.findByUserId(userId).orElse(null);

        ModelAndView view = new ModelAndView("patient/dashboard");
        view.setAttribute("patient", patient);
        return view;
    }

    @Role(nom = "patient")
    @UrlMapping(url = "/patient/fiche", method = "GET")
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

    @Role(nom = "admin")
    @UrlMapping(url = "/admin/patient/fiche", method = "GET")
    public ModelAndView adminPatientFiche(ApplicationContext context, long id) {
        PatientRepository patientRepository =
                context.getBean(PatientRepository.class);
        Patient patient = patientRepository.findById(id).orElse(null);

        ModelAndView view = new ModelAndView("admin/patient-fiche");
        view.setAttribute("patient", patient);
        view.setAttribute("consultations", patient == null
                ? java.util.List.of()
                : context.getBean(ConsultationRepository.class)
                        .findByIdPatientOrderByDateConsultationDesc(patient.getId()));
        return view;
    }
}
