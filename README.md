# AutoLoc — TP04 · IoC, DI et couche Service

Les neuf [services](src/main/java/tn/esprit/autoloc/service) reçoivent une interface Repository par constructeur. Les neuf [contrôleurs](src/main/java/tn/esprit/autoloc/web/controller) reçoivent une interface Service. Paiement expose deux opérations de lecture. La suppression d’un contrat supprime ses paiements en cascade.

## Compiler et lancer

Java 17, Maven et MySQL. Pour MySQL sur le port 3307, avec la base `autoloc_db` :

~~~powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
~~~

Pour une autre instance, utiliser `SPRING_DATASOURCE_URL` et `SPRING_DATASOURCE_USERNAME`.

## À montrer

- L’injection via `@RequiredArgsConstructor`, les champs `final`, `@Service` et [l’exception métier](src/main/java/tn/esprit/autoloc/exception/ResourceNotFoundException.java).
- Dans `ContratServiceImpl`, la garde sur l’ID à la création, l’exception en cas d’absence et la mise à jour de l’entité chargée.
- Le résultat de `mvn clean`, le démarrage MySQL et la détection des neuf repositories.
- Ouvrir [les notes de l’atelier](docs/service-notes.md).

## Captures

- [Démarrage MySQL, neuf repositories et appels aux neuf contrôleurs](docs/screenshots/01-validation.png)
- [Analyse SonarQube for IDE du package service](docs/screenshots/01-sonar-services.png)
- [Analyse SonarQube for IDE du package exception](docs/screenshots/02-sonar-exceptions.png)
- [Exécution de mvn clean](docs/screenshots/03-maven-clean.png)
- [Démarrage sur MySQL](docs/screenshots/04-demarrage-mysql-test.jpg)
- [Détection de neuf repositories dans IntelliJ](docs/screenshots/05-neuf-repositories-mysql-test.jpg)
