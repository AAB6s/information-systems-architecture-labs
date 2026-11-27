package tn.esprit.autoloc.service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContratSchedulerService {
    private static final ZoneId ZONE = ZoneId.of("Africa/Tunis");
    private final IContratRepository contratRepository;

    @Scheduled(cron = "0 0 7 * * MON-FRI", zone = "Africa/Tunis")
    @Transactional(readOnly = true)
    public void signalerContratsArrivantAEcheance() {
        LocalDateTime maintenant = LocalDateTime.now(ZONE);
        List<Contrat> contrats = identifierContratsArrivantAEcheance(maintenant);
        for (Contrat contrat : contrats) {
            log.info("Contrat {} arrivant a echeance le {} (reservation {})",
                    contrat.getIdContrat(), contrat.getReservation().getDateFin(),
                    contrat.getReservation().getIdReservation());
        }
        log.info("{} contrat(s) arrivent a echeance sous 48 heures", contrats.size());
    }

    @Transactional(readOnly = true)
    public List<Contrat> identifierContratsArrivantAEcheance(LocalDateTime maintenant) {
        LocalDateTime limite = maintenant.plusHours(48);
        return contratRepository.findByReservation_DateFinBetween(
                        maintenant.toLocalDate(), limite.toLocalDate()).stream()
                .filter(contrat -> {
                    LocalDateTime echeance = contrat.getReservation().getDateFin().atTime(LocalTime.MAX);
                    return !echeance.isBefore(maintenant) && !echeance.isAfter(limite);
                })
                .toList();
    }
}
