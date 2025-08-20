# E-shop Simple - Spring Boot REST Level 3 API

Application E-commerce simple avec Spring Boot implémentant REST Level 3 (HATEOAS).

## 📋 Table des Matières

- [🚀 Démarrage Rapide](#-démarrage-rapide)
- [🏗️ Architecture](#️-architecture)
- [🔗 REST Level 3 & HATEOAS](#-rest-level-3--hateoas)
- [📚 Endpoints API](#-endpoints-api)
- [🧪 Tests](#-tests)
- [🗄️ Base de Données](#️-base-de-données)
- [🛠️ Technologies](#️-technologies)
- [📝 Exemple d'utilisation](#-exemple-dutilisation)

## 🚀 Démarrage Rapide

```bash
# Démarrer l'application
./start.sh
```

## 🔗 URLs

- **Application** : http://localhost:8080
- **Swagger UI** : http://localhost:8080/swagger-ui.html
- **API Base** : http://localhost:8080/api

## 📋 Fonctionnalités

- **4 entités** : User, Category, Product, Order
- **REST Level 3** avec HATEOAS
- **API complète** avec Swagger UI
- **Docker** containerisé (app + MySQL)
- **Collection Postman** avec données auto-générées

## 🏗️ Architecture

### Pattern MVC Spring Boot

```
CLIENT (Postman/Web) ─── HTTP/JSON ─── CONTROLLER
                                            │
                                            ▼ @Autowired
                                       REPOSITORY
                                            │
                                            ▼ JPA/Hibernate
                                         MODEL
                                            │
                                            ▼ SQL
                                       DATABASE (MySQL)
```

### Couches de l'Application

- **CONTROLLER** (`EshopController.java`) : Endpoints REST + HATEOAS
- **REPOSITORY** (`UserRepository.java`, etc.) : Accès données JPA
- **MODEL** (`User.java`, `Product.java`, etc.) : Entités JPA
- **DATABASE** : MySQL avec tables users, categories, products, orders

## 🔗 REST Level 3 & HATEOAS

### Qu'est-ce que HATEOAS ?

**HATEOAS** = Hypermedia As The Engine Of Application State

C'est le niveau le plus avancé des APIs REST qui permet aux clients de découvrir automatiquement les actions possibles via des liens.

### Exemple de Réponse HATEOAS

```json
{
  "email": "papi@example.com",
  "firstName": "papi",
  "lastName": "Diaw",
  "_links": {
    "self": {
      "href": "http://localhost:8080/api/users/1"
    },
    "users": {
      "href": "http://localhost:8080/api/users"
    }
  }
}
```

### Avantages

- 🧗 **Navigation automatique** : Le client suit les liens sans connaître les URLs
- 🔄 **Évolution de l'API** : Changement d'URLs sans casser les clients
- 🔍 **Découverte automatique** : Le client découvre les actions possibles

## 📚 Endpoints API

### Users
- `GET /api/users` - Liste des utilisateurs
- `GET /api/users/{id}` - Utilisateur par ID
- `POST /api/users` - Créer un utilisateur

### Categories
- `GET /api/categories` - Liste des catégories
- `GET /api/categories/{id}` - Catégorie par ID
- `POST /api/categories` - Créer une catégorie

### Products
- `GET /api/products` - Liste des produits
- `GET /api/products/{id}` - Produit par ID
- `POST /api/products` - Créer un produit

### Orders
- `GET /api/orders` - Liste des commandes
- `GET /api/orders/{id}` - Commande par ID
- `POST /api/orders` - Créer une commande

## 🧪 Tests

**Collection Postman** : `docs/eshop-simple-collection.json`
- Variables dynamiques pour création automatique
- Pas besoin de saisir de données manuellement

## 🗄️ Base de Données

- **MySQL** : localhost:3306
- **Database** : eshop_db
- **Username** : eshop_user
- **Password** : eshop_password

## 🛠️ Technologies

- Spring Boot 3.1.5
- Spring Data JPA
- Spring HATEOAS
- MySQL 8.0
- Docker & Docker Compose
- Swagger UI / OpenAPI 3

## 📝 Exemple d'utilisation

```bash
# Créer une catégorie
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Electronics", "description": "Electronic devices"}'

# Créer un utilisateur
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"email": "papi@example.com", "firstName": "Papi", "lastName": "Diaw"}'
```
