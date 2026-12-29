package tn.esprit.autoloc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:atelier9")
@AutoConfigureMockMvc
@ActiveProfiles({"demo", "recherches-demo"})
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class Atelier9RechercheIntegrationTest {
    @Autowired
    private MockMvc mvc;

    @Autowired
    private IClientRepository clients;

    @Autowired
    private IVehiculeRepository vehicules;

    @Test
    void exposeLesRecherchesKeyword() throws Exception {
        LocalDate jour = LocalDate.now(ZoneId.of("Africa/Tunis"));
        Long client = clients.findByNomIgnoreCaseAndPrenomIgnoreCase("Ben Ali", "Amine")
                .get(0).getIdClient();
        Long vehicule = vehicules.findByImmatriculationIgnoreCase("TP09-RESERVE")
                .orElseThrow().getIdVehicule();

        mvc.perform(get("/recherches/contrats/client").param("nom", "ben ali").param("prenom", "amine"))
                .andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(2)));
        mvc.perform(get("/recherches/reservations/client-vehicule")
                        .param("clientId", client.toString()).param("vehiculeId", vehicule.toString())
                        .param("debut", jour.minusDays(1).toString()).param("fin", jour.plusDays(1).toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].dateFin").value(jour.plusDays(1).toString()))
                .andExpect(jsonPath("$[1].dateFin").value(jour.minusDays(1).toString()));
        mvc.perform(get("/recherches/agences/montant").param("montant", "449"))
                .andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
        mvc.perform(get("/recherches/agences/montant").param("montant", "450"))
                .andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void exposeLesRecherchesJpql() throws Exception {
        LocalDate jour = LocalDate.now(ZoneId.of("Africa/Tunis"));

        mvc.perform(get("/recherches/vehicules/disponibles").param("ville", "Tunis")
                        .param("categorie", "CITADINE").param("debut", jour.plusDays(1).toString())
                        .param("fin", jour.plusDays(2).toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].immatriculation").value("TP09-LIBRE"));
        mvc.perform(get("/recherches/agences/chiffre-affaires"))
                .andExpect(status().isOk()).andExpect(jsonPath("$[0].chiffreAffaires").value(650));
        mvc.perform(get("/recherches/contrats/echeances").param("heures", "48"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].montantTotal").value(450));
        mvc.perform(get("/recherches/clients/top5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[0].nom").value("Ben Ali"));
    }
}
