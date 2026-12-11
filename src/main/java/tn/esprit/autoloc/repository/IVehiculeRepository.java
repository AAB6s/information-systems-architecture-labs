package tn.esprit.autoloc.repository;
import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    Optional<Vehicule> findByImmatriculationIgnoreCase(String immatriculation);

    @Query("""
        select v from Vehicule v where lower(v.agence.ville) = lower(:ville)
        and v.categorie = :categorie and v.statut = :statut and not exists (
            select r.idReservation from Reservation r where r.vehicule = v
            and r.statut <> :annulee and r.dateDebut <= :fin and r.dateFin >= :debut
        ) order by v.idVehicule
        """)
    List<Vehicule> disponibles(@Param("ville") String ville, @Param("categorie") CategorieVehicule categorie,
            @Param("debut") LocalDate debut, @Param("fin") LocalDate fin,
            @Param("statut") StatutVehicule statut, @Param("annulee") StatutReservation annulee);
}
