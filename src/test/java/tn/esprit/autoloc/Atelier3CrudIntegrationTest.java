package tn.esprit.autoloc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.service.IContratService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, properties = {
        "spring.datasource.url=jdbc:h2:mem:atelier3",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
class Atelier3CrudIntegrationTest {
    @Autowired
    private IClientService clients;

    @Autowired
    private IContratService contrats;

    @Test
    void clientCrud() {
        Client client = new Client();
        client.setNom("Ben Ali");
        client.setEmail("client@example.test");
        Long id = clients.create(client).getIdClient();

        assertThat(clients.findById(id).getNom()).isEqualTo("Ben Ali");
        assertThat(clients.findAll()).extracting(Client::getIdClient).contains(id);

        client.setNom("Trabelsi");
        clients.update(id, client);
        assertThat(clients.findById(id).getNom()).isEqualTo("Trabelsi");

        clients.deleteById(id);
        assertThatThrownBy(() -> clients.findById(id)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void contratCrud() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.of(2026, 10, 9));
        contrat.setMontantTotal(BigDecimal.valueOf(200));
        contrat.setValide(false);
        Long id = contrats.create(contrat).getIdContrat();

        assertThat(contrats.findById(id).getMontantTotal()).isEqualByComparingTo("200");
        assertThat(contrats.findAll()).extracting(Contrat::getIdContrat).contains(id);

        contrat.setMontantTotal(BigDecimal.valueOf(250));
        contrats.update(id, contrat);
        assertThat(contrats.findById(id).getMontantTotal()).isEqualByComparingTo("250");

        contrats.deleteById(id);
        assertThatThrownBy(() -> contrats.findById(id)).isInstanceOf(ResourceNotFoundException.class);
    }
}
