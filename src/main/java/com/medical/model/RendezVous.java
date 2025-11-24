package com.medical.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Table(name = "rendez_vous")
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateRendezVous;

    private String type;
    private String notes;
    private String statut; // PLANIFIE, ANNULE, TERMINE

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // Constructeurs
    public RendezVous() {}

    public RendezVous(LocalDateTime dateRendezVous, String type, Patient patient) {
        this.dateRendezVous = dateRendezVous;
        this.type = type;
        this.patient = patient;
        this.statut = "PLANIFIE";
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDateRendezVous() { return dateRendezVous; }
    public void setDateRendezVous(LocalDateTime dateRendezVous) { this.dateRendezVous = dateRendezVous; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
}