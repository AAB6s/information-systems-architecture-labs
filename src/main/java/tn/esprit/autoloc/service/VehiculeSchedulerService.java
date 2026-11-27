package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeSchedulerService {
    private static final ZoneId ZONE = ZoneId.of("Africa/Tunis");
    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Scheduled(cron = "0 0 1 * * *", zone = "Africa/Tunis")
    @Transactional
    public void cloturerLocationsChaqueNuit() {
        int nombre = terminerLocationsExpirees(LocalDate.now(ZONE));
        log.info("{} location(s) terminees par le planificateur", nombre);
    }

    @Transactional
    public int terminerLocationsExpirees(LocalDate aujourdHui) {
        List<Reservation> expirees = reservationRepository.findByStatutAndDateFinBefore(
                StatutReservation.CONFIRMEE, aujourdHui);
        Set<Long> vehicules = new HashSet<>();
        for (Reservation reservation : expirees) {
            reservation.setStatut(StatutReservation.TERMINEE);
            if (reservation.getVehicule() != null) {
                vehicules.add(reservation.getVehicule().getIdVehicule());
            }
        }
        reservationRepository.saveAll(expirees);

        for (Long idVehicule : vehicules) {
            Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElseThrow();
            boolean locationEnCours = reservationRepository
                    .existsByVehicule_IdVehiculeAndStatutAndDateDebutLessThanEqualAndDateFinGreaterThanEqual(
                            idVehicule, StatutReservation.CONFIRMEE, aujourdHui, aujourdHui);
            if (vehicule.getStatut() == StatutVehicule.LOUE && !locationEnCours) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(vehicule);
            }
        }
        return expirees.size();
    }
}
