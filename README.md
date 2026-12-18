# Coworkia — Backend

Coworkia est une application de gestion d'espaces de coworking. Son MVP, réalisé dans le cadre d'une étude de faisabilité technique, couvre le site pilote **Paris République** : consultation des espaces, réservation par créneau et suivi de l'occupation.

Ce dépôt contient le backend Java **Spring Boot**. Il expose une API REST qui échange des données JSON avec le frontend Angular. Les données sont stockées dans PostgreSQL via Spring Data JPA et Hibernate.

## Démarrage local

### Prérequis

- JDK 25.
- PostgreSQL en cours d'exécution.
- Maven, ou le Maven Wrapper fourni dans le dépôt (`./mvnw` sous macOS/Linux, `.\mvnw.cmd` sous Windows).

Un IDE Java et un client HTTP comme Postman ou `curl` sont facultatifs.

### 1. Cloner le dépôt

```bash
git clone https://github.com/gmerialdo/coworkia-backend.git
cd coworkia-backend
```

### 2. Initialiser la base de données

Créez une base PostgreSQL nommée `coworkia`, puis exécutez les scripts suivants dans l'ordre depuis la racine du dépôt. Remplacez `postgres` par votre utilisateur PostgreSQL si nécessaire.

```bash
createdb -h localhost -U postgres coworkia
psql -h localhost -U postgres -d coworkia -v ON_ERROR_STOP=1 -f src/main/resources/schema.sql
psql -h localhost -U postgres -d coworkia -v ON_ERROR_STOP=1 -f src/main/resources/data.sql
```

Le script [schema.sql](src/main/resources/schema.sql) crée les tables et leurs contraintes. Le script [data.sql](src/main/resources/data.sql) ajoute les rôles, les comptes de démonstration et leurs rattachements au site pilote, ainsi que les zones et espaces de travail.

### 3. Configurer l'application

La configuration Spring Boot est définie dans [application.properties](src/main/resources/application.properties). Renseignez les variables d'environnement suivantes avant de démarrer le backend :

| Variable | Valeur pour le développement local |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/coworkia` |
| `SPRING_DATASOURCE_USERNAME` | Votre utilisateur PostgreSQL |
| `SPRING_DATASOURCE_PASSWORD` | Le mot de passe de cet utilisateur |
| `JWT_SECRET` | Une clé secrète générée localement, encodée en Base64 (au moins 32 octets avant encodage) |
| `JWT_EXPIRATION` | La durée de validité d'un jeton, en millisecondes |


### 4. Compiler et démarrer

```bash
mvn clean install
mvn spring-boot:run
```

Si Maven n'est pas installé, remplacez `mvn` par la commande du Maven Wrapper adaptée à votre système. Une fois le serveur démarré, l'API est accessible sur `http://localhost:8080`.

## API REST

Connectez-vous avec `POST /api/auth/login` pour obtenir un jeton JWT. Pour les routes protégées, ajoutez l'en-tête `Authorization: Bearer <jeton>`.

### Authentification et consultation

| Méthode | Route | Description |
| --- | --- | --- |
| `POST` | `/api/auth/login` | Authentifier un utilisateur |
| `GET` | `/api/sites` | Lister les sites accessibles |
| `GET` | `/api/sites/{siteId}` | Consulter un site |
| `GET` | `/api/sites/{siteId}/zones` | Lister les zones d'un site |
| `GET` | `/api/zones/{zoneId}/workspaces` | Lister les espaces de travail d'une zone |

### Disponibilités et réservations

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/api/sites/{siteId}/availability?date=AAAA-MM-JJ&slot=MORNING` | Consulter les disponibilités pour une date et un créneau |
| `POST` | `/api/sites/{siteId}/bookings` | Créer une réservation (`ROLE_USER`) |
| `GET` | `/api/sites/{siteId}/bookings/my-bookings` | Consulter ses réservations (`ROLE_USER`) |

Les créneaux acceptés sont `MORNING` (matin) et `AFTERNOON` (après-midi).

### Espace manager

Ces routes sont réservées aux managers du site concerné (`ROLE_MANAGER`).

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/api/sites/{siteId}/bookings` | Consulter les réservations du site |
| `GET` | `/api/sites/{siteId}/occupancy?date=AAAA-MM-JJ` | Consulter le taux d'occupation d'une journée |
| `GET` | `/api/sites/{siteId}/occupancy/history?startDate=AAAA-MM-JJ&endDate=AAAA-MM-JJ` | Consulter l'historique d'occupation sur une période |

### Codes HTTP principaux

| Code | Signification |
| --- | --- |
| `200` | Requête réussie |
| `201` | Réservation créée |
| `400` | Données ou paramètres invalides |
| `401` | Authentification requise ou invalide |
| `403` | Accès interdit |
| `404` | Ressource introuvable |
| `409` | Conflit de réservation : l'espace est déjà réservé pour cette date et ce créneau |

## Comptes de démonstration

Les deux comptes sont rattachés au site Paris République.

| Identifiant | Rôle |
| --- | --- |
| `user_demo` | `ROLE_USER` |
| `manager_demo` | `ROLE_MANAGER` |

Les mots de passe de démonstration sont à communiquer séparément.

## Architecture

Le code est organisé en couches dans [`fr.coworkia.api`](src/main/java/fr/coworkia/api).

| Package | Responsabilité |
| --- | --- |
| `config` | Configuration de Spring Security et de l'encodage des mots de passe |
| `controller` | Routes REST |
| `dto` | Objets de requête et de réponse |
| `entity` | Modèle métier et entités JPA |
| `exception` | Gestion centralisée des erreurs |
| `repository` | Accès aux données |
| `security` | Authentification JWT et chargement des utilisateurs |
| `service` | Règles métier |
