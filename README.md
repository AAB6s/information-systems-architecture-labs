# AutoLoc — TP06 · DTO, validation et erreurs centralisées

Les [DTO](src/main/java/tn/esprit/autoloc/web/dto) et [mappers](src/main/java/tn/esprit/autoloc/web/mapper) exposent les données utiles sans graphe JPA. Les contrôleurs valident les requêtes avec Jakarta Validation et le [GlobalExceptionHandler](src/main/java/tn/esprit/autoloc/web/controller/GlobalExceptionHandler.java) normalise les erreurs.

## Compiler et lancer

Java 17 et Maven. Le profil **demo** utilise une base H2 en mémoire.

~~~powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18081
~~~

[Swagger UI](http://localhost:18081/api/swagger-ui/index.html)

## À montrer

1. Importer la [collection TP06](postman/AutoLoc-TP06.postman_collection.json) et l’[environnement TP06](postman/tp06-demo.postman_environment.json). Exécuter dans l’ordre sur un serveur de démonstration neuf.
2. Créer l’agence et le véhicule, puis lire le véhicule. Réponse **200** avec les identifiants des associations.
3. Envoyer un client avec `{"nom":"Amel","email":"invalide"}`. Réponse **400**, avec erreurs par champ.
4. Lire `GET /api/vehicules/999999`. Réponse **404**, avec le même format d’erreur.

## Captures

- [DTO véhicule, HTTP 200](docs/screenshots/01-dto-reponse.png)
- [Validation par champ, HTTP 400](docs/screenshots/02-erreur-validation.png)
- [Ressource absente, HTTP 404](docs/screenshots/03-ressource-absente.png)
- [Résultat des assertions de la collection Postman](docs/screenshots/04-collection-postman.png)
