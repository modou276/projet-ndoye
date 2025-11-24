package com.medical.controller;

import com.medical.model.RendezVous;
import com.medical.model.Patient;
import com.medical.service.RendezVousService;
import com.medical.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/rendezvous")
public class RendezVousController {

    @Autowired
    private RendezVousService rendezVousService;

    @Autowired
    private PatientService patientService;

    @GetMapping
    public String listRendezVous(Model model) {
        List<RendezVous> rendezVous = rendezVousService.getAllRendezVous();
        List<Patient> patients = patientService.getAllPatients();

        // Calcul des statistiques
        long totalRendezVous = rendezVous.size();
        long rdvPlanifies = rendezVous.stream().filter(rdv -> "PLANIFIE".equals(rdv.getStatut())).count();
        long rdvConfirmes = rendezVous.stream().filter(rdv -> "CONFIRME".equals(rdv.getStatut())).count();
        long rdvAnnules = rendezVous.stream().filter(rdv -> "ANNULE".equals(rdv.getStatut())).count();

        model.addAttribute("rendezVous", rendezVous);
        model.addAttribute("rendezVousObj", new RendezVous());
        model.addAttribute("patients", patients);
        model.addAttribute("totalRendezVous", totalRendezVous);
        model.addAttribute("rdvPlanifies", rdvPlanifies);
        model.addAttribute("rdvConfirmes", rdvConfirmes);
        model.addAttribute("rdvAnnules", rdvAnnules);

        return "rendezvous";
    }

    @PostMapping
    public String addRendezVous(@ModelAttribute RendezVous rendezVous,
                                @RequestParam Long patientId) {
        Patient patient = patientService.getPatientById(patientId).orElse(null);
        if (patient != null) {
            rendezVous.setPatient(patient);
            rendezVousService.saveRendezVous(rendezVous);
        }
        return "redirect:/rendezvous";
    }

    @GetMapping("/{id}")
    public String viewRendezVous(@PathVariable Long id, Model model) {
        RendezVous rendezVous = rendezVousService.getRendezVousById(id).orElse(null);
        if (rendezVous == null) {
            return "redirect:/rendezvous";
        }
        model.addAttribute("rendezVous", rendezVous);
        return "rendezvous-details";
    }

    @GetMapping("/edit/{id}")
    public String editRendezVousForm(@PathVariable Long id, Model model) {
        RendezVous rendezVous = rendezVousService.getRendezVousById(id).orElse(null);
        List<Patient> patients = patientService.getAllPatients();
        if (rendezVous == null) {
            return "redirect:/rendezvous";
        }
        model.addAttribute("rendezVous", rendezVous);
        model.addAttribute("patients", patients);
        return "rendezvous-edit";
    }

    @PostMapping("/update/{id}")
    public String updateRendezVous(@PathVariable Long id, @ModelAttribute RendezVous rendezVous,
                                   @RequestParam Long patientId) {
        RendezVous existingRendezVous = rendezVousService.getRendezVousById(id).orElse(null);
        Patient patient = patientService.getPatientById(patientId).orElse(null);

        if (existingRendezVous != null && patient != null) {
            existingRendezVous.setDateRendezVous(rendezVous.getDateRendezVous());
            existingRendezVous.setType(rendezVous.getType());
            existingRendezVous.setStatut(rendezVous.getStatut());
            existingRendezVous.setNotes(rendezVous.getNotes());
            existingRendezVous.setPatient(patient);
            rendezVousService.saveRendezVous(existingRendezVous);
        }
        return "redirect:/rendezvous";
    }

    @PostMapping("/delete/{id}")
    public String deleteRendezVous(@PathVariable Long id) {
        rendezVousService.deleteRendezVous(id);
        return "redirect:/rendezvous";
    }

    @PostMapping("/update-status/{id}")
    public String updateRendezVousStatus(@PathVariable Long id, @RequestParam String statut) {
        RendezVous rendezVous = rendezVousService.getRendezVousById(id).orElse(null);
        if (rendezVous != null) {
            rendezVous.setStatut(statut);
            rendezVousService.saveRendezVous(rendezVous);
        }
        return "redirect:/rendezvous";
    }
}