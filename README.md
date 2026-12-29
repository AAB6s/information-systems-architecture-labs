# Initialisation du projet

Projet Spring Boot avec Maven et connexion à MySQL.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:TPFOYER_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/tp-foyer-0.0.1-SNAPSHOT.jar
```

## Captures

[Compilation et démarrage](docs/screenshots/01-validation.png)
