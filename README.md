# AutoLoc — TP08 · Scheduler

| Service | Planification Africa/Tunis | Effet |
| --- | --- | --- |
| [ContratSchedulerService](src/main/java/tn/esprit/autoloc/service/ContratSchedulerService.java) | Du lundi au vendredi à 07 h | Identifie et journalise les contrats qui arrivent à échéance dans les 48 h. |
| [VehiculeSchedulerService](src/main/java/tn/esprit/autoloc/service/VehiculeSchedulerService.java) | Tous les jours à 01 h | Clôture les locations expirées et rend le véhicule disponible s’il peut être libéré. |

La date de fin est inclusive. Un véhicule encore loué ou en maintenance garde son statut.

## Compiler et vérifier

~~~powershell
mvn clean verify
mvn "-Dtest=Atelier8SchedulerIntegrationTest" test
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18088
~~~

## À montrer

- Les deux annotations `@Scheduled`, avec leur expression cron et leur fuseau.
- [Les tests](src/test/java/tn/esprit/autoloc/Atelier8SchedulerIntegrationTest.java) démontrent la sélection des contrats à moins de 48 h et l’état des réservations et véhicules après clôture.
- Les requêtes Keyword et JPQL ont leur parcours sur [TP09](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp09).

## Captures

- [Code du cron contrats à 07 h](docs/screenshots/TP08_01_Contrats_07h.png)
- [Code du cron locations à 01 h](docs/screenshots/TP08_03_Vehicules_01h.png)
- [Code de sélection des contrats à 48 h](docs/screenshots/TP08_02_Contrats_48h.png)
- [Code de clôture des locations](docs/screenshots/TP08_04_Locations_terminees.png)
- [Exécution du scénario contrats à 48 h](docs/screenshots/01-contrats-48h.png)
- [Exécution du scénario avant et après clôture des locations](docs/screenshots/02-locations-01h.png)
- [Horaires, tests Maven et démarrage du profil demo](docs/screenshots/08-verification-maven.png)
