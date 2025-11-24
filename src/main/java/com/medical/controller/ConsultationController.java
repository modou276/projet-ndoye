package com.medical.controller;

import com.medical.model.Consultation;
import com.medical.model.Patient;
import com.medical.service.ConsultationService;
import com.medical.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/consultations")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    private PatientService patientService;

    @GetMapping
    public String listConsultations(Model model) {
        List<Consultation> consultations = consultationService.getAllConsultations();
        List<Patient> patients = patientService.getAllPatients();
        model.addAttribute("consultations", consultations);
        model.addAttribute("consultation", new Consultation());
        model.addAttribute("patients", patients);
        return "consultations";
    }

    @PostMapping
    public String addConsultation(@ModelAttribute Consultation consultation,
                                  @RequestParam Long patientId) {
        Patient patient = patientService.getPatientById(patientId).orElse(null);
        if (patient != null) {
            consultation.setPatient(patient);
            consultation.setDateConsultation(LocalDateTime.now());
            consultationService.saveConsultation(consultation);
        }
        return "redirect:/consultations";
    }

    @GetMapping("/{id}")
    public String viewConsultation(@PathVariable Long id, Model model) {
        Consultation consultation = consultationService.getConsultationById(id).orElse(null);
        if (consultation == null) {
            return "redirect:/consultations";
        }
        model.addAttribute("consultation", consultation);
        return "consultation-details";
    }

    @GetMapping("/edit/{id}")
    public String editConsultationForm(@PathVariable Long id, Model model) {
        Consultation consultation = consultationService.getConsultationById(id).orElse(null);
        List<Patient> patients = patientService.getAllPatients();
        if (consultation == null) {
            return "redirect:/consultations";
        }
        model.addAttribute("consultation", consultation);
        model.addAttribute("patients", patients);
        return "consultation-edit";
    }

    @PostMapping("/update/{id}")
    public String updateConsultation(@PathVariable Long id, @ModelAttribute Consultation consultation,
                                     @RequestParam Long patientId) {
        Consultation existingConsultation = consultationService.getConsultationById(id).orElse(null);
        Patient patient = patientService.getPatientById(patientId).orElse(null);

        if (existingConsultation != null && patient != null) {
            existingConsultation.setDateConsultation(consultation.getDateConsultation());
            existingConsultation.setSymptomes(consultation.getSymptomes());
            existingConsultation.setDiagnostic(consultation.getDiagnostic());
            existingConsultation.setPrescription(consultation.getPrescription());
            existingConsultation.setMedecin(consultation.getMedecin());
            existingConsultation.setPatient(patient);
            consultationService.saveConsultation(existingConsultation);
        }
        return "redirect:/consultations";
    }

    @PostMapping("/delete/{id}")
    public String deleteConsultation(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
        return "redirect:/consultations";
    }

    @GetMapping("/patient/{patientId}")
    public String getConsultationsByPatient(@PathVariable Long patientId, Model model) {
        List<Consultation> consultations = consultationService.getConsultationsByPatient(patientId);
        Patient patient = patientService.getPatientById(patientId).orElse(null);
        model.addAttribute("consultations", consultations);
        model.addAttribute("patient", patient);
        return "patient-consultations";
    }
}