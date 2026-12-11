package tn.esprit.autoloc;

import java.math.BigDecimal;
import java.time.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;

@Component
@Profile("demo & recherches-demo")
@RequiredArgsConstructor
public class RechercheDemo implements CommandLineRunner {
    private final IAgenceRepository agences;
    private final IVehiculeRepository vehicules;
    private final IClientRepository clients;
    private final IReservationRepository reservations;
    private final IContratRepository contrats;

    @Override
    public void run(String... args) {
        LocalDate jour = LocalDate.now(ZoneId.of("Africa/Tunis"));
        Agence agence = new Agence();
        agence.setNom("AutoLoc Tunis");
        agence.setVille("Tunis");
        agences.save(agence);
        Vehicule reserve = vehicule(agence, "TP08-RESERVE");
        vehicule(agence, "TP08-LIBRE");
        Client client = new Client();
        client.setNom("Ben Ali");
        client.setPrenom("Amine");
        client.setEmail("amine@example.test");
        client.setNumPermis("DEMO-TP08");
        clients.save(client);
        contrat(reservation(client, reserve, jour.minusDays(2), jour.minusDays(1), StatutReservation.TERMINEE), 200, jour);
        contrat(reservation(client, reserve, jour, jour.plusDays(1), StatutReservation.CONFIRMEE), 450, jour);
    }

    private Vehicule vehicule(Agence agence, String plaque) {
        Vehicule v = new Vehicule();
        v.setAgence(agence);
        v.setImmatriculation(plaque);
        v.setMarque("Renault");
        v.setModele("Clio");
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setStatut(StatutVehicule.DISPONIBLE);
        v.setTarifJournalier(BigDecimal.valueOf(90));
        return vehicules.save(v);
    }

    private Reservation reservation(Client client, Vehicule vehicule, LocalDate debut, LocalDate fin, StatutReservation statut) {
        Reservation r = new Reservation();
        r.setClient(client);
        r.setVehicule(vehicule);
        r.setDateDebut(debut);
        r.setDateFin(fin);
        r.setStatut(statut);
        return reservations.save(r);
    }

    private void contrat(Reservation reservation, long montant, LocalDate jour) {
        Contrat c = new Contrat();
        c.setReservation(reservation);
        c.setDateSignature(jour.minusDays(2));
        c.setMontantTotal(BigDecimal.valueOf(montant));
        c.setValide(true);
        contrats.save(c);
    }
}
