# IoC/DI et couche Service

Les contrôleurs et les services reçoivent leurs dépendances par constructeur.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

[Notes de l’atelier](docs/service-notes.md)

## Captures

[SonarQube · services](docs/screenshots/01-sonar-services.png) · [SonarQube · exceptions](docs/screenshots/02-sonar-exceptions.png) · [Maven clean](docs/screenshots/03-maven-clean.png)

[Démarrage MySQL](docs/screenshots/04-demarrage-mysql-test.jpg) · [Neuf repositories](docs/screenshots/05-neuf-repositories-mysql-test.jpg) · [Vérification de l’API](docs/screenshots/01-validation.png)
