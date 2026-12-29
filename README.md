# AutoLoc — Architecture des systèmes d’information

AutoLoc suit la location d’un véhicule, de sa réservation au contrat, aux paiements et à la clôture. Les branches `tp00` à `tp10` présentent les étapes du projet. La branche [`tp10`](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp10) contient l’application complète.

| Atelier | À présenter | Preuves |
| --- | --- | --- |
| [TP00 · Installation et démarrage](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp00) | Java 17, Maven et connexion MySQL | [Captures TP00](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp00#captures) |
| [TP01 · Entités JPA](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp01) | Neuf entités, identifiants et cinq énumérations | [Captures TP01](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp01#captures) |
| [TP02 · Associations JPA](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp02) | Dix tables, clés étrangères et table de jointure | [Captures TP02](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp02#captures) |
| [TP03 · Spring Data JPA](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp03) | Neuf repositories, neuf services et deux CRUD complets | [Captures TP03](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp03#captures) |
| [TP04 · IoC et injection de dépendances](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp04) | Services, contrôleurs et analyse SonarQube for IDE | [Captures TP04](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp04#captures) |
| [TP05 · Spring MVC et SpringDoc](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp05) | CRUD, Swagger et collection Postman | [Captures TP05](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp05#captures) |
| [TP06 · DTO et validation](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp06) | Réponse DTO et erreurs 400 et 404 | [Captures TP06](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp06#captures) |
| [TP07 · Affectations](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp07) | Cinq opérations persistées avec réponse DTO | [Captures TP07](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp07#captures) |
| [TP08 · Scheduler](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp08) | Contrats à 07 h et fins de location à 01 h | [Captures TP08](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp08#captures) |
| [TP09 · Keyword et JPQL](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp09) | Sept recherches validées dans Swagger | [Captures TP09](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp09#captures) |
| [TP10 · Spring AOP](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp10) | Cinq advices vérifiés sur HTTP 200 et 404 | [Captures TP10](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp10#captures) |

## Démarrer l’application complète

Avec **Java 17** et **Maven**, lancer la dernière version avec ses données de démonstration H2.

~~~powershell
git clone https://github.com/AAB6s/information-systems-architecture-labs.git
cd information-systems-architecture-labs
git switch tp10
mvn clean verify
java -jar target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18093
~~~

Ouvrir [Swagger UI](http://localhost:18093/api/swagger-ui/index.html). Les routes de l’API commencent par `/api`. La base H2 est en mémoire et les données de démonstration sont recréées au redémarrage.

## Lancer un atelier seul

Depuis le dépôt, arrêter le serveur en cours, passer à la branche de l’atelier et exécuter `mvn clean verify`. Pour lancer le JAR de l’atelier, utiliser les paramètres de la ligne correspondante.

| Branches | Base | JAR et paramètres |
| --- | --- | --- |
| `tp00` | MySQL, `tpfoyerdb` | `target/tp-foyer-0.0.1-SNAPSHOT.jar`. Port HTTP 8081 par défaut. |
| `tp01` à `tp05` | MySQL, `autoloc_db` | `target/autoloc-api-0.0.1-SNAPSHOT.jar --server.port=8081` |
| `tp06` | H2 | `target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18081` |
| `tp07` | H2 | `target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18087` |
| `tp08` | H2 | `target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo --server.port=18088` |
| `tp09` | H2 avec données de recherche | `target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18091` |
| `tp10` | H2 avec données de recherche | `target/autoloc-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=demo,recherches-demo --server.port=18093` |

Pour MySQL, le port configuré est **3307**. Renseigner `TPFOYER_DB_PASSWORD` sur TP00 ou `AUTOLOC_DB_PASSWORD` sur TP01 à TP05. Pour une autre instance, adapter `TPFOYER_DB_URL` sur TP00 ou `SPRING_DATASOURCE_URL` sur les branches AutoLoc. Les READMEs des ateliers donnent les commandes complètes.

## Validation atelier par atelier

### TP00 à TP04 · Installation, modèle et services

- **TP00.** Montrer Java 17, le build Maven, le démarrage Spring Boot et la connexion MySQL.
- **TP01.** Montrer le [modèle JPA](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp01/src/main/java/tn/esprit/autoloc/domain) et les neuf tables d’un schéma neuf. Les entités sont Agence, Client, Contrat, Employe, Equipement, Maintenance, Paiement, Reservation et Vehicule.
- **TP02.** Sur un schéma jetable, montrer la génération des tables avec `ddl-auto=create` puis le redémarrage avec `update`. Vérifier les neuf tables métier, la table `vehicule_equipements` et ses deux clés étrangères. Expliquer les liaisons agence–véhicule et agence–employé, client–réservation et véhicule–réservation, réservation–contrat, contrat–paiement, véhicule–maintenance et véhicule–équipement.
- **TP03.** Montrer `Found 9 JPA repository interfaces`, le rapport SonarQube de la remise et les deux CRUD Client et Contrat. Exécuter `mvn "-Dtest=Atelier3CrudIntegrationTest" test` pour démontrer création, recherche par ID, liste, mise à jour et suppression. [Notes Repository](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp03/docs/repository-notes.md)
- **TP04.** Suivre un appel contrôleur → service → repository. Montrer le constructeur Lombok, les dépendances `final`, la gestion des identifiants et absences, les règles métier et la lecture seule de Paiement. Présenter les deux rapports SonarQube de la remise, le résultat de `mvn clean` et le démarrage MySQL. [Notes IoC et DI](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp04/docs/service-notes.md)

### TP05 et TP06 · API REST et validation

| Atelier | Démonstration | Supports |
| --- | --- | --- |
| TP05 | Montrer le POST **201**, les deux GET **200**, le PUT **200** et le DELETE **204** pour Agence, Client et Véhicule. Dans Swagger, ouvrir les opérations et les codes documentés. Rejouer aussi les cas **400** et **404**, puis la conservation et la suppression en cascade des paiements via Contrat. | [Collection Postman](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp05/postman/AutoLoc.postman_collection.json) · [Environnement](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp05/postman/local.postman_environment.json) · [Catalogue des routes](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp05/docs/api-notes.md) |
| TP06 | Lire un véhicule **200** et montrer les identifiants d’association dans le DTO. Envoyer un e-mail invalide **400**, puis demander un ID absent **404**. Montrer les DTO, les mappers et le gestionnaire central d’erreurs. | [Collection Postman](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp06/postman/AutoLoc-TP06.postman_collection.json) · [Environnement](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp06/postman/tp06-demo.postman_environment.json) · [Gestionnaire d’erreurs](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp06/src/main/java/tn/esprit/autoloc/web/controller/GlobalExceptionHandler.java) |

La validation locale a exécuté **104 requêtes et 200 assertions** sur TP05 et **11 requêtes et 11 assertions** sur TP06.

### TP07 · Affectations

Créer les données de départ dans Swagger en suivant le README de TP07, puis exécuter ces cinq opérations. Les chemins ci-dessous sont relatifs à `/api`.

| Appel | Résultat |
| --- | --- |
| PUT `/reservations/{id}/client` | **200** et ID du nouveau client |
| PUT `/vehicules/{id}/equipements/{idEquipement}` | **200** et ID de l’équipement dans la réponse |
| POST `/vehicules/maintenance` | **200** et statut `MAINTENANCE` |
| POST `/contrats/affectation` | **201** et ID de la réservation existante |
| POST `/reservations/avec-contrat` | **201** et ID du contrat créé avec la réservation |

[Corps JSON et paramètres](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp07#à-montrer) · [Test des cinq opérations](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp07/src/test/java/tn/esprit/autoloc/Atelier7IntegrationTest.java)

### TP08 · Planification

| Cron | Comportement à montrer |
| --- | --- |
| `0 0 7 * * MON-FRI` | En heure de Tunis, identifier les contrats qui arrivent à échéance dans les 48 h. |
| `0 0 1 * * *` | En heure de Tunis, clôturer les locations expirées avec `TERMINEE`. Un véhicule libérable redevient `DISPONIBLE`. Un véhicule encore loué ou en maintenance conserve son statut. |

Exécuter `mvn "-Dtest=Atelier8SchedulerIntegrationTest" test` pour vérifier les deux traitements. [Test Scheduler](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp08/src/test/java/tn/esprit/autoloc/Atelier8SchedulerIntegrationTest.java)

### TP09 · Recherches métier

Ouvrir le groupe **TP09 - Recherches** dans Swagger. Toutes les routes sont des GET sous `/api/recherches`. **J** est la date du jour à Tunis.

| Type | Route | Exemple | Résultat |
| --- | --- | --- | --- |
| Keyword | `/contrats/client` | Ben Ali, Amine | Deux contrats |
| Keyword | `/reservations/client-vehicule` | Client 1, véhicule 1, J−1 à J+1 | Deux réservations par date de fin décroissante |
| Keyword | `/agences/montant` | Montant 300 | AutoLoc Tunis |
| JPQL | `/vehicules/disponibles` | Tunis, CITADINE, J à J+1 | `TP09-LIBRE` |
| JPQL | `/agences/chiffre-affaires` | Sans paramètre | Le total de 650 pour AutoLoc Tunis |
| JPQL | `/contrats/echeances` | 48 heures | Le contrat de 450 |
| JPQL | `/clients/top5` | Sans paramètre | Cinq clients, Amine Ben Ali en tête |

[Paramètres détaillés](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp09#à-montrer) · [Tests des sept routes](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp09/src/test/java/tn/esprit/autoloc/Atelier9RechercheIntegrationTest.java)

### TP10 · Spring AOP

| Appel | HTTP | Journal |
| --- | --- | --- |
| `GET /api/agences/1` | 200 | `BEFORE`, `AFTER_RETURNING`, `AFTER` et durée `AROUND` |
| `GET /api/agences/999999` | 404 | `BEFORE`, `AFTER_THROWING`, `AFTER` et durée `AROUND` |

Montrer le pointcut des services et les cinq advices. [Configuration AOP](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp10/src/main/java/tn/esprit/autoloc/config/AopConfig.java) · [Aspect](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp10/src/main/java/tn/esprit/autoloc/aspect/ServiceLoggingAspect.java) · [Journal des deux appels](https://github.com/AAB6s/information-systems-architecture-labs/blob/tp10/docs/screenshots/journal-aop.txt)
