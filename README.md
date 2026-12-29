# Associations JPA

Les associations d’AutoLoc génèrent neuf tables métier et une table de jointure.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

Pour recréer le schéma sur une base jetable, ajouter `--spring.jpa.hibernate.ddl-auto=create` au lancement.

## Captures

[Tables et clés étrangères](docs/screenshots/01-validation.png) · [Redémarrage en mode update](docs/screenshots/02-mode-update.png)
