# AutoLoc — Architecture des systèmes d’information

API de gestion de location de véhicules. Chaque branche présente un atelier, ses commandes de démarrage, son parcours de validation et les captures disponibles.

| Atelier | Branche | Validation |
| --- | --- | --- |
| 00 | [tp00](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp00) | JDK 17, Maven, connexion MySQL |
| 01 | [tp01](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp01) | Neuf entités et cinq énumérations |
| 02 | [tp02](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp02) | Associations JPA, clés étrangères et table de jointure |
| 03 | [tp03](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp03) | Neuf repositories et services, CRUD Client et Contrat |
| 04 | [tp04](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp04) | IoC, injection par constructeur et règles de service |
| 05 | [tp05](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp05) | REST CRUD, Swagger et collection Postman |
| 06 | [tp06](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp06) | DTO, validation et erreurs centralisées |
| 07 | [tp07](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp07) | Cinq opérations d’affectation |
| 08 | [tp08](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp08) | Planification des contrats et des fins de location |
| 09 | [tp09](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp09) | Trois requêtes dérivées et quatre requêtes JPQL |
| 10 | [tp10](https://github.com/AAB6s/information-systems-architecture-labs/tree/tp10) | Journalisation Spring AOP |

~~~powershell
git switch tp10
mvn clean verify
~~~

Pour préparer un atelier, ouvrir son README. Les ateliers TP00 à TP05 utilisent MySQL pour la démonstration. À partir de TP06, le profil `demo` lance l’API avec H2.
