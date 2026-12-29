# Affectations avec Spring Data JPA

Cinq opérations d’affectation relient les réservations, clients, véhicules, équipements, maintenances et contrats.

## Exécution

Java 17 et Maven.

```powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18087
```

[Swagger UI](http://localhost:18087/api/swagger-ui/index.html)

## Captures

[Client](docs/screenshots/01-affecter-client.png) · [Équipement](docs/screenshots/02-affecter-equipement.png) · [Maintenance](docs/screenshots/03-affecter-maintenance.png) · [Contrat](docs/screenshots/04-affecter-contrat.png) · [Réservation avec contrat](docs/screenshots/05-reservation-et-contrat.png)

[Tests](docs/screenshots/06-tests-reussis.png) · [Démarrage](docs/screenshots/07-demarrage-demo.png)
