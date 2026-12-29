# Spring MVC et SpringDoc

Le CRUD des véhicules, clients et agences est exposé en REST et documenté dans Swagger.

## Exécution

Java 17, Maven et MySQL sur le port 3307.

```powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

[Swagger UI](http://localhost:8081/api/swagger-ui/index.html) · [Collection Postman](postman/AutoLoc.postman_collection.json) · [Environnement](postman/local.postman_environment.json)

## Captures

[Collection Postman](docs/screenshots/01-collection-postman.png) · [Requête invalide · 400](docs/screenshots/02-requete-invalide.png) · [Ressource absente · 404](docs/screenshots/03-ressource-absente.png)

| Ressource | POST | GET liste | GET détail | PUT | DELETE |
| --- | --- | --- | --- | --- | --- |
| Agence | [201](docs/screenshots/agences-01-post.png) | [200](docs/screenshots/agences-02-get-liste.png) | [200](docs/screenshots/agences-03-get-detail.png) | [200](docs/screenshots/agences-04-put.png) | [204](docs/screenshots/agences-05-delete.png) |
| Client | [201](docs/screenshots/clients-01-post.png) | [200](docs/screenshots/clients-02-get-liste.png) | [200](docs/screenshots/clients-03-get-detail.png) | [200](docs/screenshots/clients-04-put.png) | [204](docs/screenshots/clients-05-delete.png) |
| Véhicule | [201](docs/screenshots/vehicules-01-post.png) | [200](docs/screenshots/vehicules-02-get-liste.png) | [200](docs/screenshots/vehicules-03-get-detail.png) | [200](docs/screenshots/vehicules-04-put.png) | [204](docs/screenshots/vehicules-05-delete.png) |
