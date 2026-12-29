# AutoLoc — TP00 · Démarrage Spring Boot et Maven

Le projet de démarrage `tp-foyer` vérifie Java 17, Maven, Spring Boot et la connexion MySQL.

## Compiler et lancer

~~~powershell
java -version
mvn -version
$env:TPFOYER_DB_PASSWORD = "<mot de passe MySQL local>"
mvn clean verify
java -jar target/tp-foyer-0.0.1-SNAPSHOT.jar
~~~

Le port HTTP par défaut est **8081**. MySQL utilise **127.0.0.1:3307** et la base `tpfoyerdb`. Adapter `TPFOYER_DB_URL`, `TPFOYER_DB_USER` ou `SERVER_PORT` si nécessaire. La route `/` répond 404 au démarrage.

## À montrer

- La version Java et le résultat de Maven.
- La connexion du pool Hikari à MySQL et le démarrage de `TpFoyerApplication`.
- [Paramètres Spring](src/main/resources/application.properties) et [dépendances Maven](pom.xml).

## Captures

- [Java, compilation Maven et démarrage MySQL](docs/screenshots/01-validation.png)
