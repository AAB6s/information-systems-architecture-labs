# Spring Data JPA et Repository

Neuf repositories et services, avec un CRUD complet pour Client et Contrat.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

[Notes Repository](docs/repository-notes.md)

## Captures

[SonarQube](docs/screenshots/TP03-SonarQube.png) · [Neuf repositories](docs/screenshots/TP03-9-Repositories.png) · [Tests CRUD](docs/screenshots/01-validation.png)
