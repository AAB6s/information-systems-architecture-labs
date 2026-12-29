# AutoLoc — TP05 · Spring MVC et SpringDoc

Les [contrôleurs](src/main/java/tn/esprit/autoloc/web/controller) exposent le CRUD de Véhicule, Client et Agence, ainsi que les autres routes du projet. `@Operation` et `@ApiResponse` documentent les appels. Paiement reste en lecture seule et s’écrit via Contrat.

## Compiler et lancer

Java 17, Maven et MySQL. Pour MySQL sur le port 3307, avec la base `autoloc_db` :

~~~powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
~~~

Pour une autre instance, utiliser `SPRING_DATASOURCE_URL` et `SPRING_DATASOURCE_USERNAME`.

[Swagger UI](http://localhost:8081/api/swagger-ui/index.html) · [Catalogue des routes](docs/api-notes.md)

## À montrer

- Importer la [collection Postman](postman/AutoLoc.postman_collection.json) et l’[environnement local](postman/local.postman_environment.json), puis lancer la collection complète sur une base de démonstration vide.
- Pour Véhicule, Client et Agence, montrer POST **201**, GET liste et détail **200**, PUT **200** et DELETE **204**. Montrer aussi une entrée refusée **400** et un ID absent **404**.
- Ouvrir les opérations et les codes générés dans Swagger. Pour le scénario Contrat/Paiement, vérifier que le PUT conserve les paiements et que le DELETE du contrat les supprime.

## Captures

- [Collection Postman exécutée · 104 requêtes et 200 assertions réussies](docs/screenshots/01-collection-postman.png)
- [Requête invalide · HTTP 400](docs/screenshots/02-requete-invalide.png)
- [Ressource absente · HTTP 404](docs/screenshots/03-ressource-absente.png)

| Ressource | POST | GET liste | GET détail | PUT | DELETE |
| --- | --- | --- | --- | --- | --- |
| Véhicule | [POST](docs/screenshots/vehicules-01-post.png) | [GET liste](docs/screenshots/vehicules-02-get-liste.png) | [GET détail](docs/screenshots/vehicules-03-get-detail.png) | [PUT](docs/screenshots/vehicules-04-put.png) | [DELETE](docs/screenshots/vehicules-05-delete.png) |
| Client | [POST](docs/screenshots/clients-01-post.png) | [GET liste](docs/screenshots/clients-02-get-liste.png) | [GET détail](docs/screenshots/clients-03-get-detail.png) | [PUT](docs/screenshots/clients-04-put.png) | [DELETE](docs/screenshots/clients-05-delete.png) |
| Agence | [POST](docs/screenshots/agences-01-post.png) | [GET liste](docs/screenshots/agences-02-get-liste.png) | [GET détail](docs/screenshots/agences-03-get-detail.png) | [PUT](docs/screenshots/agences-04-put.png) | [DELETE](docs/screenshots/agences-05-delete.png) |
