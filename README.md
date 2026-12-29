# AutoLoc — TP09 · Requêtes Keyword et JPQL

Trois requêtes dérivées de noms de méthodes et quatre requêtes `@Query`, exposées dans [RechercheController](src/main/java/tn/esprit/autoloc/web/controller/RechercheController.java).

## Compiler et lancer

Java 17 et Maven. Le profil **demo** utilise une base H2 en mémoire.

~~~powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18091
~~~

[Swagger UI](http://localhost:18091/api/swagger-ui/index.html)

Dans Swagger, ouvrir **TP09 - Recherches**. Le profil prépare l’agence AutoLoc Tunis, les véhicules `TP09-RESERVE` et `TP09-LIBRE`, et six clients. Amine Ben Ali et le premier véhicule ont chacun l’ID **1** sur une base de démonstration neuve.

## À montrer

Toutes les routes sont des GET sous `/api/recherches`. **J** désigne la date du jour à Tunis. Saisir les dates au format `AAAA-MM-JJ`.

| Type | Route | Paramètres de démonstration | Résultat attendu |
| --- | --- | --- | --- |
| Keyword | `/contrats/client` | `nom=Ben Ali`, `prenom=Amine` | Deux contrats |
| Keyword | `/reservations/client-vehicule` | `clientId=1`, `vehiculeId=1`, `debut=J-1`, `fin=J+1` | Deux réservations triées par fin décroissante |
| Keyword | `/agences/montant` | `montant=300` | AutoLoc Tunis |
| JPQL | `/vehicules/disponibles` | `ville=Tunis`, `categorie=CITADINE`, `debut=J`, `fin=J+1` | Uniquement `TP09-LIBRE` |
| JPQL | `/agences/chiffre-affaires` | Aucun | AutoLoc Tunis totalise 650 |
| JPQL | `/contrats/echeances` | `heures=48` | Le contrat de 450 |
| JPQL | `/clients/top5` | Aucun | Cinq clients, Amine Ben Ali en tête |

Les intervalles sont inclusifs. Une réservation annulée ne bloque pas un véhicule. Une échéance sans heure est fixée à la fin du jour de réservation, heure de Tunis.

[Tests des sept routes](src/test/java/tn/esprit/autoloc/Atelier9RechercheIntegrationTest.java).

## Captures

- [Keyword · contrats du client](docs/screenshots/01-contrats-client.png)
- [Keyword · réservations triées par date de fin](docs/screenshots/02-reservations-client-vehicule.png)
- [Keyword · agences au-dessus du montant](docs/screenshots/03-agences-montant.png)
- [JPQL · véhicules disponibles](docs/screenshots/04-vehicules-disponibles.png)
- [JPQL · chiffre d’affaires par agence](docs/screenshots/05-agences-chiffre-affaires.png)
- [JPQL · échéances dans les 48 h](docs/screenshots/06-contrats-echeances.png)
- [JPQL · cinq premiers clients](docs/screenshots/07-clients-top5.png)
