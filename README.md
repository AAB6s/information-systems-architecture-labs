# AutoLoc — TP01 · Les entités JPA

Les neuf entités sont Agence, Client, Contrat, Employe, Equipement, Maintenance, Paiement, Reservation et Vehicule. Les cinq énumérations sont CategorieVehicule, ModePaiement, RoleEmploye, StatutReservation et StatutVehicule.

## Compiler et lancer

Java 17, Maven et MySQL. Pour MySQL sur le port 3307, avec la base `autoloc_db` :

~~~powershell
$env:AUTOLOC_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081
~~~

Pour une autre instance, utiliser `SPRING_DATASOURCE_URL` et `SPRING_DATASOURCE_USERNAME`.

## À montrer

- Le [modèle JPA](src/main/java/tn/esprit/autoloc/domain) et les identifiants générés.
- Le démarrage et `SHOW TABLES;` dans une base neuve, avec neuf tables métier. Utiliser un schéma propre à TP01 pour obtenir le bon décompte.

## Captures

- [Compilation et neuf tables dans MySQL](docs/screenshots/01-validation.png)
