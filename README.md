# AutoLoc — TP07 · Affectations Spring Data JPA

Les cinq opérations retournent des DTO. Les contrôleurs transmettent les paramètres aux [services](src/main/java/tn/esprit/autoloc/service) qui réalisent et enregistrent les affectations.

## Compiler et lancer

Java 17 et Maven. Le profil **demo** utilise une base H2 en mémoire.

~~~powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18087
~~~

[Swagger UI](http://localhost:18087/api/swagger-ui/index.html)

## À montrer

Créer une agence, un véhicule, un équipement GPS, deux clients et une réservation via Swagger. Garder les identifiants et choisir une période unique pour cette réservation.

| Appel sous `/api` | Paramètres | Résultat |
| --- | --- | --- |
| PUT `/reservations/{id}/client` | `nom` et `prenom` du deuxième client | 200, `clientId` modifié |
| PUT `/vehicules/{id}/equipements/{idEquipement}` | ID véhicule et ID GPS | 200, ID GPS dans `equipementIds` |
| POST `/vehicules/maintenance` | `description` et `immatriculation` | 200, statut `MAINTENANCE` |
| POST `/contrats/affectation` | `dateSignature`, `dateDebut`, `dateFin` correspondant à la réservation | 201, `reservationId` |
| POST `/reservations/avec-contrat` | Corps ci-dessous, avec les bons ID | 201, `contratId` |

~~~json
{
  "reservation": {
    "dateDebut": "2027-02-10",
    "dateFin": "2027-02-12",
    "statut": "EN_ATTENTE",
    "clientId": 1,
    "vehiculeId": 1
  },
  "dateSignature": "2027-02-01",
  "montantTotal": 210,
  "valide": false
}
~~~

[Le test d’intégration](src/test/java/tn/esprit/autoloc/Atelier7IntegrationTest.java) crée les données et vérifie les cinq scénarios.

## Captures

- [Affectation du client](docs/screenshots/01-affecter-client.png)
- [Ajout du GPS au véhicule](docs/screenshots/02-affecter-equipement.png)
- [Création d’une maintenance](docs/screenshots/03-affecter-maintenance.png)
- [Affectation du contrat à une réservation existante](docs/screenshots/04-affecter-contrat.png)
- [Création de la réservation et de son contrat](docs/screenshots/05-reservation-et-contrat.png)
- [Tests et compilation](docs/screenshots/06-tests-reussis.png)
- [Démarrage sur le profil demo](docs/screenshots/07-demarrage-demo.png)
