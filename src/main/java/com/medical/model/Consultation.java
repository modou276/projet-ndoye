package com.medical.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Table(name = "consultations")
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateConsultation;

    @Column(length = 1000)
    private String symptomes;

    @Column(length = 1000)
    private String diagnostic;

    @Column(length = 1000)
    private String prescription;

    private String medecin;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // Constructeurs
    public Consultation() {}

    public Consultation(LocalDateTime dateConsultation, String medecin, Patient patient) {
        this.dateConsultation = dateConsultation;
        this.medecin = medecin;
        this.patient = patient;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDateConsultation() { return dateConsultation; }
    public void setDateConsultation(LocalDateTime dateConsultation) { this.dateConsultation = dateConsultation; }

    public String getSymptomes() { return symptomes; }
    public void setSymptomes(String symptomes) { this.symptomes = symptomes; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public String getMedecin() { return medecin; }
    public void setMedecin(String medecin) { this.medecin = medecin; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
}