package tn.esprit.autoloc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.ContratSchedulerService;
import tn.esprit.autoloc.service.VehiculeSchedulerService;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
class Atelier8SchedulerIntegrationTest {
    @Autowired private ContratSchedulerService contratScheduler;
    @Autowired private VehiculeSchedulerService vehiculeScheduler;
    @Autowired private IContratRepository contrats;
    @Autowired private IReservationRepository reservations;
    @Autowired private IVehiculeRepository vehicules;

    @Test
    void identifieUniquementLesEcheancesDansLes48Heures() {
        LocalDate jour = LocalDate.of(2027, 5, 10);
        Contrat aujourdhui = contrat(jour);
        Contrat demain = contrat(jour.plusDays(1));
        contrat(jour.plusDays(2));
        contrat(jour.minusDays(1));

        Set<Long> identifiants = contratScheduler.identifierContratsArrivantAEcheance(
                LocalDateTime.of(2027, 5, 10, 7, 0)).stream()
                .map(Contrat::getIdContrat).collect(java.util.stream.Collectors.toSet());

        assertEquals(Set.of(aujourdhui.getIdContrat(), demain.getIdContrat()), identifiants);
    }

    @Test
    void clotureLesLocationsExpireesSansLibererUnVehiculeEncoreLoueOuEnMaintenance() {
        LocalDate jour = LocalDate.of(2027, 5, 10);
        Vehicule libre = vehicule("TP08-LIBRE", StatutVehicule.LOUE);
        Reservation expiree = reservation(jour.minusDays(3), jour.minusDays(1), libre,
                StatutReservation.CONFIRMEE);

        Vehicule encoreLoue = vehicule("TP08-LOUE", StatutVehicule.LOUE);
        Reservation ancienne = reservation(jour.minusDays(3), jour.minusDays(1), encoreLoue,
                StatutReservation.CONFIRMEE);
        Reservation enCours = reservation(jour, jour.plusDays(1), encoreLoue,
                StatutReservation.CONFIRMEE);

        Vehicule maintenance = vehicule("TP08-MAINT", StatutVehicule.MAINTENANCE);
        Reservation ancienneMaintenance = reservation(jour.minusDays(3), jour.minusDays(1), maintenance,
                StatutReservation.CONFIRMEE);

        Vehicule dernierJour = vehicule("TP08-AUJ", StatutVehicule.LOUE);
        Reservation nonExpiree = reservation(jour.minusDays(1), jour, dernierJour,
                StatutReservation.CONFIRMEE);

        assertEquals(3, vehiculeScheduler.terminerLocationsExpirees(jour));
        assertEquals(StatutReservation.TERMINEE, reservations.findById(expiree.getIdReservation()).orElseThrow().getStatut());
        assertEquals(StatutReservation.TERMINEE, reservations.findById(ancienne.getIdReservation()).orElseThrow().getStatut());
        assertEquals(StatutReservation.TERMINEE, reservations.findById(ancienneMaintenance.getIdReservation()).orElseThrow().getStatut());
        assertEquals(StatutReservation.CONFIRMEE, reservations.findById(enCours.getIdReservation()).orElseThrow().getStatut());
        assertEquals(StatutReservation.CONFIRMEE, reservations.findById(nonExpiree.getIdReservation()).orElseThrow().getStatut());
        assertEquals(StatutVehicule.DISPONIBLE, vehicules.findById(libre.getIdVehicule()).orElseThrow().getStatut());
        assertEquals(StatutVehicule.LOUE, vehicules.findById(encoreLoue.getIdVehicule()).orElseThrow().getStatut());
        assertEquals(StatutVehicule.MAINTENANCE, vehicules.findById(maintenance.getIdVehicule()).orElseThrow().getStatut());
        assertEquals(StatutVehicule.LOUE, vehicules.findById(dernierJour.getIdVehicule()).orElseThrow().getStatut());
        assertTrue(reservations.existsById(nonExpiree.getIdReservation()));
    }

    private Contrat contrat(LocalDate fin) {
        Reservation reservation = reservation(fin.minusDays(2), fin, null, StatutReservation.CONFIRMEE);
        Contrat contrat = new Contrat();
        contrat.setDateSignature(fin.minusDays(3));
        contrat.setMontantTotal(BigDecimal.valueOf(100));
        contrat.setValide(true);
        contrat.setReservation(reservation);
        return contrats.save(contrat);
    }

    private Vehicule vehicule(String immatriculation, StatutVehicule statut) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(BigDecimal.valueOf(70));
        vehicule.setStatut(statut);
        return vehicules.save(vehicule);
    }

    private Reservation reservation(LocalDate debut, LocalDate fin, Vehicule vehicule, StatutReservation statut) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(debut);
        reservation.setDateFin(fin);
        reservation.setVehicule(vehicule);
        reservation.setStatut(statut);
        return reservations.save(reservation);
    }
}
