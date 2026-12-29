# Spring AOP

Cinq advices journalisent les appels aux services, leur durée et les exceptions.

## Exécution

Java 17 et Maven.

```powershell
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18093
```

[Swagger UI](http://localhost:18093/api/swagger-ui/index.html)

## Captures

[Swagger · 200](docs/screenshots/swagger-http-200.png) · [Journal · 200](docs/screenshots/aop-http-200.png) · [Swagger · 404](docs/screenshots/swagger-http-404.png) · [Journal · 404](docs/screenshots/aop-http-404.png) · [Journal complet](docs/screenshots/journal-aop.txt)
