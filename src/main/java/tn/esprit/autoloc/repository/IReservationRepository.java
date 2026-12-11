package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByDateDebutAndDateFin(LocalDate dateDebut, LocalDate dateFin);
    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);
    boolean existsByVehicule_IdVehiculeAndStatutAndDateDebutLessThanEqualAndDateFinGreaterThanEqual(
            Long idVehicule, StatutReservation statut, LocalDate debut, LocalDate fin);

    List<Reservation> findByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDescIdReservationDesc(Long clientId, Long vehiculeId, LocalDate debut, LocalDate fin);
}
