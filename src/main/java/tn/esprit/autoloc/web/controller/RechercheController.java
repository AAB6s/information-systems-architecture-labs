package tn.esprit.autoloc.web.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.service.RechercheService;
import tn.esprit.autoloc.web.dto.*;

@RestController
@RequestMapping("/recherches")
@Tag(name = "TP08 - Recherches")
@RequiredArgsConstructor
public class RechercheController {
    private final RechercheService service;

    @GetMapping("/contrats/client")
    public List<ContratResponse> contratsClient(@RequestParam String nom, @RequestParam String prenom) {
        return service.contratsClient(nom, prenom);
    }

    @GetMapping("/reservations/client-vehicule")
    public List<ReservationResponse> reservationsClientVehicule(@RequestParam Long clientId, @RequestParam Long vehiculeId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.reservationsClientVehicule(clientId, vehiculeId, debut, fin);
    }

    @GetMapping("/agences/montant")
    public List<AgenceResponse> agencesMontant(@RequestParam BigDecimal montant) {
        return service.agencesMontant(montant);
    }

    @GetMapping("/vehicules/disponibles")
    public List<VehiculeResponse> vehiculesDisponibles(@RequestParam String ville, @RequestParam CategorieVehicule categorie, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.vehiculesDisponibles(ville, categorie, debut, fin);
    }

    @GetMapping("/agences/chiffre-affaires")
    public List<ChiffreAgence> chiffreAffaires() {
        return service.chiffreAffaires();
    }

    @GetMapping("/contrats/echeances")
    public List<ContratResponse> echeances(@RequestParam int heures) {
        return service.echeances(heures);
    }

    @GetMapping("/clients/top5")
    public List<ClientClassement> topClients() {
        return service.topClients();
    }
}
