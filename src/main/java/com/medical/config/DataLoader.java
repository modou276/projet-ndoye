package com.medical.config;

import com.medical.model.Patient;
import com.medical.model.Consultation;
import com.medical.model.RendezVous;
import com.medical.repository.PatientRepository;
import com.medical.repository.ConsultationRepository;
import com.medical.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Override
    public void run(String... args) throws Exception {
        // Création de patients de test
        Patient patient1 = new Patient("Dupont", "Jean", LocalDate.of(1980, 5, 15), "jean.dupont@email.com");
        patient1.setTelephone("01 23 45 67 89");
        patient1.setAdresse("123 Rue de Paris, 75001 Paris");

        Patient patient2 = new Patient("Martin", "Marie", LocalDate.of(1975, 8, 22), "marie.martin@email.com");
        patient2.setTelephone("01 98 76 54 32");
        patient2.setAdresse("456 Avenue des Champs, 75008 Paris");

        patientRepository.save(patient1);
        patientRepository.save(patient2);

        // Création de consultations de test
        Consultation consultation1 = new Consultation(LocalDateTime.now().minusDays(2), "Dr. Smith", patient1);
        consultation1.setSymptomes("Fièvre, toux, fatigue");
        consultation1.setDiagnostic("Grippe saisonnière");
        consultation1.setPrescription("Paracétamol 1g 3 fois par jour, repos");

        Consultation consultation2 = new Consultation(LocalDateTime.now().minusDays(1), "Dr. Johnson", patient2);
        consultation2.setSymptomes("Douleurs abdominales, nausées");
        consultation2.setDiagnostic("Gastro-entérite");
        consultation2.setPrescription("Solution de réhydratation, diète");

        consultationRepository.save(consultation1);
        consultationRepository.save(consultation2);

        // Création de rendez-vous de test
        RendezVous rdv1 = new RendezVous(LocalDateTime.now().plusDays(7), "Consultation de suivi", patient1);
        RendezVous rdv2 = new RendezVous(LocalDateTime.now().plusDays(14), "Bilan annuel", patient2);

        rendezVousRepository.save(rdv1);
        rendezVousRepository.save(rdv2);

        System.out.println("Données de test chargées avec succès!");
    }
}