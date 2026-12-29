# Scheduler

Les échéances des contrats sont vérifiées à 7 h en semaine et les locations expirées sont clôturées à 1 h chaque jour, heure de Tunis.

## Exécution

Java 17 et Maven.

```powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18088
```

## Captures

[Planification des contrats](docs/screenshots/TP08_01_Contrats_07h.png) · [Sélection sous 48 h](docs/screenshots/TP08_02_Contrats_48h.png) · [Test des échéances](docs/screenshots/01-contrats-48h.png)

[Planification des clôtures](docs/screenshots/TP08_03_Vehicules_01h.png) · [Clôture des locations](docs/screenshots/TP08_04_Locations_terminees.png) · [Test de clôture](docs/screenshots/02-locations-01h.png) · [Tests Maven](docs/screenshots/08-verification-maven.png)
