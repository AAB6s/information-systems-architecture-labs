# AutoLoc — TP03 · Spring Data JPA et services

Neuf [repositories](src/main/java/tn/esprit/autoloc/repository) `JpaRepository<Entité, Long>` et neuf [services](src/main/java/tn/esprit/autoloc/service). Client et Contrat couvrent les cinq opérations CRUD demandées. Les autres services exposent la lecture.

## Compiler et lancer

Java 17, Maven et MySQL. Pour MySQL sur le port 3307, avec la base `autoloc_db` :

~~~powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
~~~

Pour une autre instance, utiliser `SPRING_DATASOURCE_URL` et `SPRING_DATASOURCE_USERNAME`.

Le build exécute [les deux parcours CRUD](src/test/java/tn/esprit/autoloc/Atelier3CrudIntegrationTest.java) sur H2. Le démarrage de l’application utilise MySQL.

## À montrer

- Au démarrage, le journal affiche `Found 9 JPA repository interfaces`.
- Dérouler pour Client et Contrat la création, la recherche par ID, la liste, la modification et la suppression dans les tests.
- Ouvrir [les notes Repository](docs/repository-notes.md).

## Captures

- [Neuf repositories détectés et deux parcours CRUD réussis](docs/screenshots/01-validation.png)
- [Analyse SonarQube for IDE de la remise](docs/screenshots/TP03-SonarQube.png)
- [Détection de neuf repositories dans IntelliJ](docs/screenshots/TP03-9-Repositories.png)
