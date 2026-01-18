# 📚 Internship Management System (JEE)

> Système de gestion des stages développé avec Jakarta EE, Hibernate et JAX-RS

[![Java](https://img.shields.io/badge/Java-19-orange.svg)](https://www.oracle.com/java/)
[![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-9.1-blue.svg)](https://jakarta.ee/)
[![Hibernate](https://img.shields.io/badge/Hibernate-5.6.10-green.svg)](https://hibernate.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

---

## 📋 Table des matières

1. [Description du projet](#-description-du-projet)
2. [Fonctionnalités](#-fonctionnalités)
3. [Architecture technique](#-architecture-technique)
4. [Technologies utilisées](#-technologies-utilisées)
5. [Prérequis](#-prérequis)
6. [Installation et déploiement](#-installation-et-déploiement)
7. [Structure du projet](#-structure-du-projet)
8. [API REST](#-api-rest)
9. [Modèle de données](#-modèle-de-données)
10. [Auteurs](#-auteurs)
11. [Licence](#-licence)

---

## 📖 Description du projet

Le **Internship Management System** est une application web Java EE permettant de gérer les stages universitaires. Elle offre une API RESTful complète pour la gestion des étudiants, des entreprises partenaires et des stages.

### Objectifs pédagogiques

Ce projet a été développé dans le cadre du module **Développement Java EE** (Semestre 9) et met en pratique :

- L'architecture **multi-couches** (Entity - DAO - Service - REST)
- La persistance des données avec **JPA/Hibernate**
- L'injection de dépendances avec **CDI**
- Le développement d'API RESTful avec **JAX-RS**
- Les bonnes pratiques de développement (Design Patterns, DTOs, etc.)

---

## ✨ Fonctionnalités

### Gestion des étudiants
- ✅ Création, modification, suppression d'étudiants
- ✅ Recherche par ID ou email
- ✅ Liste de tous les étudiants
- ✅ Validation des données (email unique, champs obligatoires)

### Gestion des entreprises
- ✅ CRUD complet sur les entreprises partenaires
- ✅ Informations : nom, secteur d'activité, ville
- ✅ Association avec les stages proposés

### Gestion des stages
- ✅ Création de stages avec dates de début/fin
- ✅ Association étudiant ↔ entreprise
- ✅ Validation des périodes (date fin > date début)
- ✅ Recherche des stages par étudiant

---

## 🏗 Architecture technique

```
┌─────────────────────────────────────────────────────────────┐
│                     CLIENT (Frontend)                        │
│              Angular / React / Vue.js / Postman             │
└─────────────────────────┬───────────────────────────────────┘
                          │ HTTP/REST (JSON)
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                      REST LAYER                              │
│     StudentResource │ CompanyResource │ InternshipResource   │
│                  CorsFilter │ GlobalExceptionMapper          │
└─────────────────────────┬───────────────────────────────────┘
                          │ @Inject (CDI)
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                    SERVICE LAYER                             │
│    StudentService │ CompanyService │ InternshipService       │
│              @Transactional │ Business Logic                 │
└─────────────────────────┬───────────────────────────────────┘
                          │ @Inject (CDI)
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                      DAO LAYER                               │
│       GenericDAO<T> (abstract)                               │
│    StudentDAO │ CompanyDAO │ InternshipDAO                   │
│              @PersistenceContext (JPA)                       │
└─────────────────────────┬───────────────────────────────────┘
                          │ JDBC
                          ▼
┌─────────────────────────────────────────────────────────────┐
│                    BASE DE DONNÉES                           │
│                        MySQL 8.0                             │
│         student │ company │ internship                       │
└─────────────────────────────────────────────────────────────┘
```

### Design Patterns utilisés

| Pattern | Implémentation | Description |
|---------|----------------|-------------|
| **DAO (Data Access Object)** | `GenericDAO<T>` | Abstraction de l'accès aux données |
| **DTO (Data Transfer Object)** | `StudentDTO`, `InternshipDTO`, `CompanyDTO` | Objets de transfert pour l'API |
| **Singleton** | `@ApplicationScoped` | Services et DAOs en scope singleton |
| **Generic Repository** | `GenericDAO<T>` | Opérations CRUD génériques réutilisables |

---

## 🛠 Technologies utilisées

### Backend
| Technologie | Version | Rôle |
|-------------|---------|------|
| Java | 19 | Langage de programmation |
| Jakarta EE | 9.1 | Plateforme entreprise |
| JAX-RS (Jersey) | 4.0 | API RESTful |
| JPA (Hibernate) | 5.6.10 | ORM / Persistance |
| CDI (Weld) | 6.0.3 | Injection de dépendances |
| MySQL Connector | 8.0.30 | Driver JDBC |

### Build & Outils
| Outil | Rôle |
|-------|------|
| Maven | Gestion des dépendances et build |
| WildFly / JBoss | Serveur d'applications |
| Git | Contrôle de version |

---

## ⚙ Prérequis

Avant d'installer le projet, assurez-vous d'avoir :

- **JDK 19** ou supérieur
- **Maven 3.8+**
- **MySQL 8.0** (ou MariaDB)
- **WildFly 27+** (ou JBoss EAP 8)
- **Git**

---

## 🚀 Installation et déploiement

### 1. Cloner le dépôt

```bash
git clone https://github.com/Houssam1998/Internship_Management_JEE.git
cd Internship_Management_JEE
```

### 2. Configurer la base de données

Créer la base de données MySQL :

```sql
CREATE DATABASE internship_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'internship_user'@'localhost' IDENTIFIED BY 'votre_mot_de_passe';
GRANT ALL PRIVILEGES ON internship_db.* TO 'internship_user'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Configurer la datasource WildFly

Ajouter dans `standalone.xml` :

```xml
<datasource jndi-name="java:jboss/datasources/InternshipDS" pool-name="InternshipDS">
    <connection-url>jdbc:mysql://localhost:3306/internship_db</connection-url>
    <driver>mysql</driver>
    <security>
        <user-name>internship_user</user-name>
        <password>votre_mot_de_passe</password>
    </security>
</datasource>
```

### 4. Compiler le projet

```bash
./mvnw clean package
```

### 5. Déployer sur WildFly

```bash
cp target/internship-management.war $WILDFLY_HOME/standalone/deployments/
```

### 6. Démarrer le serveur

```bash
$WILDFLY_HOME/bin/standalone.sh
```

L'API sera accessible à : `http://localhost:8080/internship-management/api`

---

## 📁 Structure du projet

```
internship-management/
├── src/
│   ├── main/
│   │   ├── java/com/school/internship/
│   │   │   ├── dao/                    # Couche d'accès aux données
│   │   │   │   ├── GenericDAO.java     # DAO générique abstrait
│   │   │   │   ├── StudentDAO.java
│   │   │   │   ├── CompanyDAO.java
│   │   │   │   └── InternshipDAO.java
│   │   │   ├── dto/                    # Data Transfer Objects
│   │   │   │   ├── StudentDTO.java
│   │   │   │   ├── CompanyDTO.java
│   │   │   │   └── InternshipDTO.java
│   │   │   ├── entity/                 # Entités JPA
│   │   │   │   ├── Student.java
│   │   │   │   ├── Company.java
│   │   │   │   └── Internship.java
│   │   │   ├── rest/                   # Ressources REST
│   │   │   │   ├── RestApplication.java
│   │   │   │   ├── StudentResource.java
│   │   │   │   ├── CompanyResource.java
│   │   │   │   ├── InternshipResource.java
│   │   │   │   ├── CorsFilter.java
│   │   │   │   └── GlobalExceptionMapper.java
│   │   │   └── service/                # Couche métier
│   │   │       ├── StudentService.java
│   │   │       ├── CompanyService.java
│   │   │       └── InternshipService.java
│   │   ├── resources/
│   │   │   └── META-INF/
│   │   │       ├── persistence.xml     # Configuration JPA
│   │   │       └── beans.xml           # Configuration CDI
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           └── beans.xml
│   └── test/                           # Tests unitaires
├── docs/
│   └── API.md                          # Documentation API
├── pom.xml                             # Configuration Maven
├── README.md                           # Ce fichier
├── CONTRIBUTING.md                     # Guide de contribution
└── LICENSE                             # Licence MIT
```

---

## 🔌 API REST

L'API expose les endpoints suivants (base URL : `/api`):

### Étudiants (`/api/students`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/students` | Liste tous les étudiants |
| `GET` | `/students/{id}` | Récupère un étudiant par ID |
| `POST` | `/students` | Crée un nouvel étudiant |
| `PUT` | `/students/{id}` | Modifie un étudiant |
| `DELETE` | `/students/{id}` | Supprime un étudiant |

### Entreprises (`/api/companies`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/companies` | Liste toutes les entreprises |
| `GET` | `/companies/{id}` | Récupère une entreprise par ID |
| `POST` | `/companies` | Crée une nouvelle entreprise |
| `PUT` | `/companies/{id}` | Modifie une entreprise |
| `DELETE` | `/companies/{id}` | Supprime une entreprise |

### Stages (`/api/internships`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/internships` | Liste tous les stages |
| `GET` | `/internships/{id}` | Récupère un stage par ID |
| `GET` | `/internships/student/{studentId}` | Stages d'un étudiant |
| `POST` | `/internships?studentId=X&companyId=Y` | Crée un nouveau stage |
| `PUT` | `/internships/{id}` | Modifie un stage |
| `DELETE` | `/internships/{id}` | Supprime un stage |

📄 Voir la [documentation API complète](docs/API.md) pour les exemples de requêtes/réponses.

---

## 💾 Modèle de données

### Diagramme Entité-Relation

```
┌─────────────┐       ┌──────────────┐       ┌─────────────┐
│   STUDENT   │       │  INTERNSHIP  │       │   COMPANY   │
├─────────────┤       ├──────────────┤       ├─────────────┤
│ id (PK)     │──┐    │ id (PK)      │    ┌──│ id (PK)     │
│ first_name  │  │    │ title        │    │  │ name        │
│ last_name   │  └───►│ student_id(FK)│    │  │ sector      │
│ email       │       │ company_id(FK)│◄───┘  │ city        │
│ promotion   │       │ start_date   │       └─────────────┘
└─────────────┘       │ end_date     │
                      │ description  │
                      └──────────────┘
```

### Cardinalités
- **Student → Internship** : 1:N (Un étudiant peut avoir plusieurs stages)
- **Company → Internship** : 1:N (Une entreprise peut proposer plusieurs stages)
- **Internship → Student** : N:1 (Un stage appartient à un seul étudiant)
- **Internship → Company** : N:1 (Un stage est dans une seule entreprise)

---

## 👨‍💻 Auteurs

| Nom | Rôle | Contact |
|-----|------|---------|
| **Houssam** | Développeur Principal | [GitHub](https://github.com/Houssam1998) |

### Encadrement

- **Module** : Développement Java EE Avancé
- **Établissement** : Université Euro-Méditerranéenne de Fès (UEMF)
- **Année universitaire** : 2025-2026 (Semestre 9)

---

## 📄 Licence

Ce projet est sous licence **MIT**. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

```
MIT License

Copyright (c) 2026 Houssam

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software...
```

---

## 🙏 Remerciements

- Équipe pédagogique du département Informatique de l'UEMF
- Communauté Jakarta EE pour la documentation
- Contributeurs open source des bibliothèques utilisées

---

<p align="center">
  <i>Développé avec ❤️ à l'UEMF</i>
</p>
