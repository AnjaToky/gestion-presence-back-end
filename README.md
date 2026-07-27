# Presence Back-End

API REST de gestion de présence des employés, développée avec Spring Boot dans le cadre d'un exercice de L3 Java. Elle couvre la gestion des services, des employés, du pointage entrée/sortie, des périodes d'absence et des heures supplémentaires.

## Stack technique

- **Java 17**
- **Spring Boot 4.1.0** (Spring Web MVC, Spring Data JPA)
- **MySQL** (via `mysql-connector-j`)
- **Hibernate** comme fournisseur JPA
- **springdoc-openapi** — documentation interactive Swagger UI

## Architecture

Le projet suit une architecture en couches classique :

```
Controller  →  Service  →  Repository  →  Base de données
```

- **`controller`** : expose les endpoints REST, traduit les résultats/exceptions en réponses HTTP (codes de statut).
- **`service`** : contient la logique métier (règles de validation, calculs, orchestration) — utilisé quand cette logique dépasse le simple CRUD (ex. `PresenceService`, `PeriodeAbsenceService`).
- **`repository`** : interfaces Spring Data JPA, requêtes dérivées du nom de méthode.
- **`model`** : entités JPA.
- **`exception`** : exceptions métier custom (ex. `EmployeIntrouvableException`), attrapées dans les contrôleurs pour renvoyer le bon code HTTP.

Pour les entités simples (`Services`) sans règle métier particulière, le contrôleur accède directement au repository, sans couche service intermédiaire.

## Modèle de données (MCD)

| Entité | Clé primaire | Description |
|---|---|---|
| `Services` | `code_service` (String) | Service/département de l'entreprise |
| `Employe` | `matricule` (String) | Employé, rattaché à un `Services` |
| `Presence` | `id_presence` (auto) | Pointage journalier d'un employé |
| `PeriodeAbsence` | `id_abscence` (auto) | Demande d'absence (congé, maladie, etc.) |
| `HeureSup` | `id_heure_sup` (auto) | Heures supplémentaires liées à une `Presence` |

Statuts et types gérés via des enums (`@Enumerated(EnumType.STRING)`) : `StatutEmploye`, `StatutPaiement`, `StatutValidation`, `TypeAbsence`, `Majoration`.

> `HeureSup` est modélisée (entité + relation vers `Presence`) mais n'a pas encore de repository/service/controller dédié.

## Endpoints principaux

### `/api/services`
| Méthode | Chemin | Description |
|---|---|---|
| GET | `/` | Liste tous les services |
| GET | `/{codeService}` | Détail d'un service |
| POST | `/` | Créer un service |
| PUT | `/{codeService}` | Modifier un service |
| DELETE | `/{codeService}` | Supprimer un service |

### `/api/employes`
| Méthode | Chemin | Description |
|---|---|---|
| GET | `/` | Liste tous les employés |
| GET | `/recherche?matricule=&nom=&service=` | Recherche multicritère |
| POST | `/` | Créer un employé (valide l'existence du service) |
| PUT | `/{matricule}` | Modifier un employé |
| PATCH | `/{matricule}/statut?statutEmploye=` | Changer le statut (actif/suspendu/...) |
| DELETE | `/{matricule}` | Supprimer un employé |

### `/api/presences`
| Méthode | Chemin | Description |
|---|---|---|
| POST | `/entree/{matricule}` | Pointage d'entrée (horodatage automatique, bloque le double pointage) |
| POST | `/sortie/{matricule}` | Pointage de sortie |
| PUT | `/{idPresence}` | Correction manuelle d'une présence |
| DELETE | `/{idPresence}` | Supprimer une présence |
| GET | `/` | Liste toutes les présences |
| GET | `/{matricule}?dateDebut=&dateFin=` | Présences d'un employé sur une période |
| GET | `/service/{codeService}?dateDebut=&dateFin=` | Présences d'un service sur une période |
| GET | `/date/{date}` | Présences globales pour une date donnée |
| GET | `/absences-injustifiees?dateDebut=&dateFin=` | Absences injustifiées sur une période |

### `/api/absence`
| Méthode | Chemin | Description |
|---|---|---|
| GET | `/` | Liste toutes les périodes d'absence |
| POST | `/{matricule}` | Créer une demande d'absence (statut initial forcé à `EN_ATTENTE`) |

## Configuration

La configuration se trouve dans [`src/main/resources/application.properties`](src/main/resources/application.properties) :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/presence_services
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

Adapter l'utilisateur/mot de passe MySQL selon l'environnement. La base `presence_services` doit exister ; les tables sont créées/mises à jour automatiquement par Hibernate (`ddl-auto=update`).

## Lancer le projet

```bash
./mvnw spring-boot:run
```

L'API démarre sur `http://localhost:8080`.

## Documentation interactive (Swagger)

Une fois l'application lancée :

- Interface Swagger UI : `http://localhost:8080/swagger-ui.html`
- Spécification OpenAPI brute : `http://localhost:8080/v3/api-docs`
