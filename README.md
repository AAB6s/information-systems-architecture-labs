# AutoLoc — TP10 · Spring AOP

[AopConfig.java](src/main/java/tn/esprit/autoloc/config/AopConfig.java) active les proxies. [ServiceLoggingAspect.java](src/main/java/tn/esprit/autoloc/aspect/ServiceLoggingAspect.java) journalise les appels aux méthodes publiques des services, leur durée et le type de l’exception éventuelle.

## Compiler et lancer

Java 17 et Maven. Le profil **demo** utilise une base H2 en mémoire.

~~~powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18093
~~~

[Swagger UI](http://localhost:18093/api/swagger-ui/index.html)

## À montrer

| Appel Swagger | HTTP | Journal attendu |
| --- | --- | --- |
| `GET /api/agences/1` | 200 | `BEFORE`, `AFTER_RETURNING`, `AFTER`, `AROUND` avec durée |
| `GET /api/agences/999999` | 404 | `BEFORE`, `AFTER_THROWING` avec `ResourceNotFoundException`, `AFTER`, `AROUND` avec durée |

Conserver une capture de chaque appel avec les lignes de journal correspondantes. Joindre les deux classes Java liées ci-dessus si la plateforme de remise demande les fichiers source.

## Captures

- [Swagger · appel réussi](docs/screenshots/swagger-http-200.png)
- [Journal de l’appel réussi](docs/screenshots/aop-http-200.png)
- [Swagger · appel en erreur](docs/screenshots/swagger-http-404.png)
- [Journal de l’appel en erreur](docs/screenshots/aop-http-404.png)
- [Extrait texte du journal des deux appels](docs/screenshots/journal-aop.txt)
