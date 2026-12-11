# AutoLoc — TP08

Atelier 8 : planificateurs des contrats (lundi-vendredi à 07:00) et des fins de location (chaque jour à 01:00), fuseau Africa/Tunis.

Tests : `mvn clean verify` (profil `demo` avec H2).

## Recherches métier

Swagger : http://localhost:18091/api/swagger-ui/index.html (groupe de routes « TP08 - Recherches »).

Pour créer les données de démonstration dans H2 :

```powershell
mvn "-DskipTests" package
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18091
```

Toutes les routes commencent par `/api/recherches`.

| Type | GET | Paramètres |
|---|---|---|
| Keyword | /contrats/client | nom, prenom |
| Keyword | /reservations/client-vehicule | clientId, vehiculeId, debut, fin |
| Keyword | /agences/montant | montant |
| JPQL | /vehicules/disponibles | ville, categorie, debut, fin |
| JPQL | /agences/chiffre-affaires | Aucun |
| JPQL | /contrats/echeances | heures |
| JPQL | /clients/top5 | Aucun |

Les intervalles de dates sont inclusifs. Une réservation annulée ne bloque pas la disponibilité. Les échéances sont interprétées à la fin du jour de réservation en heure de Tunis.
