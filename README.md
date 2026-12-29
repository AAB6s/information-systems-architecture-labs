# Entités JPA

Le modèle AutoLoc comprend neuf entités JPA et cinq énumérations.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

## Captures

[Démarrage et tables MySQL](docs/screenshots/01-validation.png)
