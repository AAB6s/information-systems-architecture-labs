package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.*;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;
import tn.esprit.autoloc.web.dto.*;
import tn.esprit.autoloc.web.mapper.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RechercheService {
    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IClientRepository clientRepository;
    private final ContratMapper contratMapper;
    private final ReservationMapper reservationMapper;
    private final AgenceMapper agenceMapper;
    private final VehiculeMapper vehiculeMapper;

    public List<ContratResponse> contratsClient(String nom, String prenom) {
        return contratRepository.findByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(nom, prenom).stream().map(contratMapper::toResponse).toList();
    }

    public List<ReservationResponse> reservationsClientVehicule(Long clientId, Long vehiculeId, LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Période inversée");
        return reservationRepository.findByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDescIdReservationDesc(clientId, vehiculeId, debut, fin).stream().map(reservationMapper::toResponse).toList();
    }

    public List<AgenceResponse> agencesMontant(BigDecimal montant) {
        return agenceRepository.findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(montant).stream().map(agenceMapper::toResponse).toList();
    }

    public List<VehiculeResponse> vehiculesDisponibles(String ville, CategorieVehicule categorie, LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Période inversée");
        return vehiculeRepository.disponibles(ville, categorie, debut, fin, StatutVehicule.DISPONIBLE, StatutReservation.ANNULEE).stream().map(vehiculeMapper::toResponse).toList();
    }

    public List<ChiffreAgence> chiffreAffaires() {
        return agenceRepository.chiffreAffaires();
    }

    public List<ContratResponse> echeances(int heures) {
        if (heures < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Heures négatives");
        LocalDateTime maintenant = LocalDateTime.now(ZoneId.of("Africa/Tunis"));
        LocalDateTime limite = maintenant.plusHours(heures);
        // Une date sans heure est échue en fin de journée.
        LocalDate fin = limite.toLocalDate();
        if (limite.toLocalTime().isBefore(LocalTime.MAX)) fin = fin.minusDays(1);
        if (fin.isBefore(maintenant.toLocalDate())) return List.of();
        return contratRepository.echeances(maintenant.toLocalDate(), fin).stream().map(contratMapper::toResponse).toList();
    }

    public List<ClientClassement> topClients() {
        return clientRepository.classement(PageRequest.of(0, 5));
    }
}
