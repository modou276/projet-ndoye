package com.medical.controller;

import com.medical.model.Patient;
import com.medical.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public String listPatients(Model model) {
        List<Patient> patients = patientService.getAllPatients();
        model.addAttribute("patients", patients);
        model.addAttribute("patient", new Patient());
        return "patients";
    }

    @PostMapping
    public String addPatient(@ModelAttribute Patient patient) {
        patientService.savePatient(patient);
        return "redirect:/patients";
    }

    @GetMapping("/search")
    public String searchPatients(@RequestParam String nom, Model model) {
        List<Patient> patients = patientService.searchPatients(nom);
        model.addAttribute("patients", patients);
        model.addAttribute("patient", new Patient());
        return "patients";
    }

    @GetMapping("/{id}")
    public String viewPatient(@PathVariable Long id, Model model) {
        Patient patient = patientService.getPatientById(id).orElse(null);
        if (patient == null) {
            return "redirect:/patients";
        }
        model.addAttribute("patient", patient);
        return "patient-details";
    }

    @GetMapping("/edit/{id}")
    public String editPatientForm(@PathVariable Long id, Model model) {
        Patient patient = patientService.getPatientById(id).orElse(null);
        if (patient == null) {
            return "redirect:/patients";
        }
        model.addAttribute("patient", patient);
        return "patient-edit";
    }

    @PostMapping("/update/{id}")
    public String updatePatient(@PathVariable Long id, @ModelAttribute Patient patient) {
        Patient existingPatient = patientService.getPatientById(id).orElse(null);
        if (existingPatient != null) {
            existingPatient.setNom(patient.getNom());
            existingPatient.setPrenom(patient.getPrenom());
            existingPatient.setDateNaissance(patient.getDateNaissance());
            existingPatient.setEmail(patient.getEmail());
            existingPatient.setTelephone(patient.getTelephone());
            existingPatient.setAdresse(patient.getAdresse());
            patientService.savePatient(existingPatient);
        }
        return "redirect:/patients";
    }

    @PostMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "redirect:/patients";
    }
}