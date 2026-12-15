package com.kolocare.controllers;

import com.kolocare.models.Etablissement;
import com.kolocare.models.Medecin;
import com.kolocare.models.MedecinEtablissement;
import com.kolocare.models.Medicament;
import com.kolocare.repository.EtablissementRepository;
import com.kolocare.repository.MedecinEtablissementRepository;
import com.kolocare.repository.MedecinRepository;
import com.kolocare.repository.MedicamentRepository;
import mg.itu.rohymvc.annotation.Controller;
import mg.itu.rohymvc.annotation.Role;
import mg.itu.rohymvc.annotation.UrlMapping;
import mg.itu.rohymvc.vue.ModelAndView;
import org.springframework.context.ApplicationContext;

import java.time.LocalDate;

@Controller
public class ReferentielController {
    @Role(nom = "admin") @UrlMapping(url = "/etablissements", method = "GET")
    public ModelAndView etablissements(ApplicationContext context) {
        ModelAndView view = new ModelAndView("referentiels/etablissements");
        view.setAttribute("etablissements", context.getBean(EtablissementRepository.class).findAll());
        return view;
    }

    @Role(nom = "admin") @UrlMapping(url = "/etablissements/save", method = "POST")
    public ModelAndView saveEtablissement(ApplicationContext context, Etablissement etablissement) {
        context.getBean(EtablissementRepository.class).save(etablissement);
        return etablissements(context);
    }

    @Role(nom = "admin") @UrlMapping(url = "/medecins", method = "GET")
    public ModelAndView medecins(ApplicationContext context) {
        ModelAndView view = new ModelAndView("referentiels/medecins");
        view.setAttribute("medecins", context.getBean(MedecinRepository.class).findAll());
        view.setAttribute("etablissements", context.getBean(EtablissementRepository.class).findByStatutTrueOrderByNomAsc());
        return view;
    }

    @Role(nom = "admin") @UrlMapping(url = "/medecins/save", method = "POST")
    public ModelAndView saveMedecin(ApplicationContext context, Medecin medecin) {
        context.getBean(MedecinRepository.class).save(medecin);
        return medecins(context);
    }

    @Role(nom = "admin") @UrlMapping(url = "/affectations/save", method = "POST")
    public ModelAndView saveAffectation(ApplicationContext context, Long idMedecin,
                                        Long idEtablissement, LocalDate dateDebut) {
        if (dateDebut == null) dateDebut = LocalDate.now();
        MedecinEtablissement a = new MedecinEtablissement();
        a.setIdMedecin(idMedecin); a.setIdEtablissement(idEtablissement); a.setDateDebut(dateDebut);
        context.getBean(MedecinEtablissementRepository.class).save(a);
        return medecins(context);
    }

    @Role(nom = "admin") @UrlMapping(url = "/medicaments", method = "GET")
    public ModelAndView medicaments(ApplicationContext context) {
        ModelAndView view = new ModelAndView("referentiels/medicaments");
        view.setAttribute("medicaments", context.getBean(MedicamentRepository.class).findAll());
        return view;
    }

    @Role(nom = "admin") @UrlMapping(url = "/medicaments/save", method = "POST")
    public ModelAndView saveMedicament(ApplicationContext context, Medicament medicament) {
        context.getBean(MedicamentRepository.class).save(medicament);
        return medicaments(context);
    }
}
