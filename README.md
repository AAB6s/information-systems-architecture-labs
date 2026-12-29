# Requêtes Keyword et JPQL

L’API expose trois requêtes dérivées et quatre requêtes JPQL.

## Exécution

Java 17 et Maven.

```powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18091
```

[Swagger UI](http://localhost:18091/api/swagger-ui/index.html)

## Captures

**Keyword** · [Contrats par client](docs/screenshots/01-contrats-client.png) · [Réservations triées](docs/screenshots/02-reservations-client-vehicule.png) · [Agences par montant](docs/screenshots/03-agences-montant.png)

**JPQL** · [Véhicules disponibles](docs/screenshots/04-vehicules-disponibles.png) · [Chiffre d’affaires](docs/screenshots/05-agences-chiffre-affaires.png) · [Échéances](docs/screenshots/06-contrats-echeances.png) · [Top 5 des clients](docs/screenshots/07-clients-top5.png)
