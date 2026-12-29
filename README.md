# DTO et validation

L’API utilise des DTO pour les échanges, valide les données et centralise les erreurs.

## Exécution

Java 17 et Maven.

```powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18081
```

[Swagger UI](http://localhost:18081/api/swagger-ui/index.html) · [Collection Postman](postman/AutoLoc-TP06.postman_collection.json) · [Environnement](postman/tp06-demo.postman_environment.json)

## Captures

[Réponse DTO](docs/screenshots/01-dto-reponse.png) · [Validation · 400](docs/screenshots/02-erreur-validation.png) · [Ressource absente · 404](docs/screenshots/03-ressource-absente.png) · [Collection Postman](docs/screenshots/04-collection-postman.png)
