# AutoLoc — TP02 · Associations JPA

Les [entités](src/main/java/tn/esprit/autoloc/domain) lient les agences à leurs véhicules et employés, les réservations aux clients et véhicules, le contrat à sa réservation et ses paiements, la maintenance au véhicule et les véhicules aux équipements.

## Compiler et lancer

Java 17, Maven et MySQL. Pour MySQL sur le port 3307, avec la base `autoloc_db` :

~~~powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
~~~

Pour une autre instance, utiliser `SPRING_DATASOURCE_URL` et `SPRING_DATASOURCE_USERNAME`.

## À montrer

- Le résultat Maven et [application.properties](src/main/resources/application.properties) avec `ddl-auto=update`.
- Dans une base **jetable et vide**, lancer une fois le JAR avec `--spring.jpa.hibernate.ddl-auto=create`. Au prochain lancement, retirer l’option pour retrouver `update`.
- Dans MySQL, `SHOW TABLES;` affiche neuf tables métier et `vehicule_equipements`. `SHOW CREATE TABLE vehicule_equipements;` affiche les deux clés étrangères. Le contrat et sa réservation sont en relation un-à-un.

## Captures

- [Compilation, dix tables et clés étrangères](docs/screenshots/01-validation.png)
- [Redémarrage du même schéma en mode update](docs/screenshots/02-mode-update.png)
