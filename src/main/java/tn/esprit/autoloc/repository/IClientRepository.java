package tn.esprit.autoloc.repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.web.dto.ClientClassement;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import tn.esprit.autoloc.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    @Query("""
        select new tn.esprit.autoloc.web.dto.ClientClassement(c.idClient, c.nom, c.prenom, count(r))
        from Client c join c.reservations r group by c.idClient, c.nom, c.prenom
        order by count(r) desc, c.idClient asc
        """)
    List<ClientClassement> classement(Pageable pageable);
}
