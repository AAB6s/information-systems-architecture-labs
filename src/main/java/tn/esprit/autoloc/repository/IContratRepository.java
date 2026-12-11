package tn.esprit.autoloc.repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByReservation_DateFinBetween(LocalDate debut, LocalDate fin);

    List<Contrat> findByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(String nom, String prenom);
    @Query("select c from Contrat c where c.reservation.dateFin between :debut and :fin order by c.reservation.dateFin, c.idContrat")
    List<Contrat> echeances(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}
