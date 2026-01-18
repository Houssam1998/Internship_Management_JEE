# 📖 Documentation API REST

> Documentation complète de l'API RESTful du système de gestion des stages

**Base URL** : `http://localhost:8080/internship-management/api`

**Content-Type** : `application/json`

---

## 📋 Table des matières

1. [Vue d'ensemble](#vue-densemble)
2. [Authentification](#authentification)
3. [Codes de réponse HTTP](#codes-de-réponse-http)
4. [Endpoints Étudiants](#endpoints-étudiants)
5. [Endpoints Entreprises](#endpoints-entreprises)
6. [Endpoints Stages](#endpoints-stages)
7. [Gestion des erreurs](#gestion-des-erreurs)

---

## 🔍 Vue d'ensemble

L'API suit les principes REST et utilise les méthodes HTTP standards :

| Méthode | Usage |
|---------|-------|
| `GET` | Récupérer des ressources |
| `POST` | Créer une nouvelle ressource |
| `PUT` | Modifier une ressource existante |
| `DELETE` | Supprimer une ressource |

---

## 🔐 Authentification

> ⚠️ **Note** : Cette version ne nécessite pas d'authentification. L'implémentation de JWT est prévue pour une version future.

---

## 📊 Codes de réponse HTTP

| Code | Signification | Description |
|------|---------------|-------------|
| `200` | OK | Requête réussie |
| `201` | Created | Ressource créée avec succès |
| `204` | No Content | Suppression réussie |
| `400` | Bad Request | Données invalides |
| `404` | Not Found | Ressource introuvable |
| `500` | Internal Server Error | Erreur serveur |

---

## 👨‍🎓 Endpoints Étudiants

### Lister tous les étudiants

```http
GET /api/students
```

**Réponse** `200 OK` :
```json
[
  {
    "id": 1,
    "firstName": "Mohamed",
    "lastName": "Alaoui",
    "email": "m.alaoui@ueuromed.org",
    "promotion": "2024-2025",
    "internships": []
  },
  {
    "id": 2,
    "firstName": "Fatima",
    "lastName": "Bennani",
    "email": "f.bennani@ueuromed.org",
    "promotion": "2024-2025",
    "internships": []
  }
]
```

---

### Récupérer un étudiant par ID

```http
GET /api/students/{id}
```

**Paramètres** :
| Nom | Type | Description |
|-----|------|-------------|
| `id` | Long | ID de l'étudiant |

**Réponse** `200 OK` :
```json
{
  "id": 1,
  "firstName": "Mohamed",
  "lastName": "Alaoui",
  "email": "m.alaoui@ueuromed.org",
  "promotion": "2024-2025",
  "internships": [
    {
      "id": 1,
      "title": "Développeur Full Stack",
      "startDate": "2026-02-01",
      "endDate": "2026-07-31",
      "description": "Stage de fin d'études en développement web"
    }
  ]
}
```

**Réponse** `404 Not Found` :
```json
{
  "message": "Étudiant introuvable"
}
```

---

### Créer un étudiant

```http
POST /api/students
```

**Corps de la requête** :
```json
{
  "firstName": "Karim",
  "lastName": "Tazi",
  "email": "k.tazi@ueuromed.org",
  "promotion": "2024-2025"
}
```

**Règles de validation** :
| Champ | Règle | Message d'erreur |
|-------|-------|------------------|
| `firstName` | Obligatoire | "Le prénom est obligatoire" |
| `lastName` | Obligatoire | "Le nom est obligatoire" |
| `email` | Obligatoire, format email, unique | "Email invalide" / "L'email est obligatoire" |
| `promotion` | Obligatoire | "La promotion est obligatoire" |

**Réponse** `201 Created` :
```json
{
  "id": 3,
  "firstName": "Karim",
  "lastName": "Tazi",
  "email": "k.tazi@ueuromed.org",
  "promotion": "2024-2025",
  "internships": []
}
```

**Réponse** `400 Bad Request` (email existant) :
```json
{
  "message": "Un étudiant avec cet email existe déjà"
}
```

---

### Modifier un étudiant

```http
PUT /api/students/{id}
```

**Paramètres** :
| Nom | Type | Description |
|-----|------|-------------|
| `id` | Long | ID de l'étudiant |

**Corps de la requête** :
```json
{
  "firstName": "Karim",
  "lastName": "Tazi",
  "email": "karim.tazi@ueuromed.org",
  "promotion": "2025-2026"
}
```

**Réponse** `200 OK` :
```json
{
  "id": 3,
  "firstName": "Karim",
  "lastName": "Tazi",
  "email": "karim.tazi@ueuromed.org",
  "promotion": "2025-2026",
  "internships": []
}
```

---

### Supprimer un étudiant

```http
DELETE /api/students/{id}
```

**Paramètres** :
| Nom | Type | Description |
|-----|------|-------------|
| `id` | Long | ID de l'étudiant |

**Réponse** `204 No Content` : (pas de corps)

---

## 🏢 Endpoints Entreprises

### Lister toutes les entreprises

```http
GET /api/companies
```

**Réponse** `200 OK` :
```json
[
  {
    "id": 1,
    "name": "OCP Group",
    "sector": "Industrie",
    "city": "Casablanca",
    "internships": []
  },
  {
    "id": 2,
    "name": "Capgemini Maroc",
    "sector": "Informatique",
    "city": "Casablanca",
    "internships": []
  }
]
```

---

### Récupérer une entreprise par ID

```http
GET /api/companies/{id}
```

**Paramètres** :
| Nom | Type | Description |
|-----|------|-------------|
| `id` | Long | ID de l'entreprise |

**Réponse** `200 OK` :
```json
{
  "id": 1,
  "name": "OCP Group",
  "sector": "Industrie",
  "city": "Casablanca",
  "internships": [
    {
      "id": 1,
      "title": "Ingénieur Process",
      "startDate": "2026-03-01",
      "endDate": "2026-08-31",
      "description": "Stage en ingénierie industrielle"
    }
  ]
}
```

---

### Créer une entreprise

```http
POST /api/companies
```

**Corps de la requête** :
```json
{
  "name": "Atos Maroc",
  "sector": "Informatique",
  "city": "Rabat"
}
```

**Règles de validation** :
| Champ | Règle | Message d'erreur |
|-------|-------|------------------|
| `name` | Obligatoire | "Le nom de l'entreprise est obligatoire" |
| `sector` | Optionnel | - |
| `city` | Optionnel | - |

**Réponse** `201 Created` :
```json
{
  "id": 3,
  "name": "Atos Maroc",
  "sector": "Informatique",
  "city": "Rabat",
  "internships": []
}
```

---

### Modifier une entreprise

```http
PUT /api/companies/{id}
```

**Corps de la requête** :
```json
{
  "name": "Atos Morocco",
  "sector": "Digital Services",
  "city": "Rabat"
}
```

**Réponse** `200 OK` :
```json
{
  "id": 3,
  "name": "Atos Morocco",
  "sector": "Digital Services",
  "city": "Rabat",
  "internships": []
}
```

---

### Supprimer une entreprise

```http
DELETE /api/companies/{id}
```

**Réponse** `204 No Content`

---

## 📋 Endpoints Stages

### Lister tous les stages

```http
GET /api/internships
```

**Réponse** `200 OK` :
```json
[
  {
    "id": 1,
    "title": "Développeur Full Stack",
    "startDate": "2026-02-01",
    "endDate": "2026-07-31",
    "description": "Stage de fin d'études en développement web"
  },
  {
    "id": 2,
    "title": "Data Analyst",
    "startDate": "2026-03-01",
    "endDate": "2026-08-31",
    "description": "Stage en analyse de données"
  }
]
```

---

### Récupérer un stage par ID

```http
GET /api/internships/{id}
```

**Réponse** `200 OK` :
```json
{
  "id": 1,
  "title": "Développeur Full Stack",
  "startDate": "2026-02-01",
  "endDate": "2026-07-31",
  "description": "Stage de fin d'études en développement web"
}
```

---

### Récupérer les stages d'un étudiant

```http
GET /api/internships/student/{studentId}
```

**Paramètres** :
| Nom | Type | Description |
|-----|------|-------------|
| `studentId` | Long | ID de l'étudiant |

**Réponse** `200 OK` :
```json
[
  {
    "id": 1,
    "title": "Développeur Full Stack",
    "startDate": "2026-02-01",
    "endDate": "2026-07-31",
    "description": "Stage de fin d'études",
    "company": {
      "id": 2,
      "name": "Capgemini Maroc"
    }
  }
]
```

---

### Créer un stage

```http
POST /api/internships?studentId={studentId}&companyId={companyId}
```

**Paramètres de requête** :
| Nom | Type | Description |
|-----|------|-------------|
| `studentId` | Long | ID de l'étudiant |
| `companyId` | Long | ID de l'entreprise |

**Corps de la requête** :
```json
{
  "title": "Ingénieur DevOps",
  "startDate": "2026-04-01",
  "endDate": "2026-09-30",
  "description": "Stage en infrastructure cloud et CI/CD"
}
```

**Règles de validation** :
| Champ | Règle | Message d'erreur |
|-------|-------|------------------|
| `title` | Obligatoire | "Le titre est obligatoire" |
| `startDate` | Obligatoire | "La date de début est obligatoire" |
| `endDate` | Obligatoire, après startDate | "La date de fin est obligatoire" / "La date de fin doit être après la date de début" |
| `description` | Optionnel | - |
| `studentId` | Doit exister | "Étudiant introuvable" |
| `companyId` | Doit exister | "Entreprise introuvable" |

**Réponse** `201 Created` :
```json
{
  "id": 3,
  "title": "Ingénieur DevOps",
  "startDate": "2026-04-01",
  "endDate": "2026-09-30",
  "description": "Stage en infrastructure cloud et CI/CD"
}
```

**Réponse** `400 Bad Request` (dates invalides) :
```json
{
  "message": "La date de fin doit être après la date de début"
}
```

---

### Modifier un stage

```http
PUT /api/internships/{id}
```

**Corps de la requête** :
```json
{
  "title": "Ingénieur DevOps Senior",
  "startDate": "2026-04-01",
  "endDate": "2026-10-31",
  "description": "Stage étendu en infrastructure cloud"
}
```

**Réponse** `200 OK` :
```json
{
  "id": 3,
  "title": "Ingénieur DevOps Senior",
  "startDate": "2026-04-01",
  "endDate": "2026-10-31",
  "description": "Stage étendu en infrastructure cloud"
}
```

---

### Supprimer un stage

```http
DELETE /api/internships/{id}
```

**Réponse** `204 No Content`

---

## ⚠️ Gestion des erreurs

### Format des erreurs

Toutes les erreurs retournent un JSON avec la structure suivante :

```json
{
  "error": "Bad Request",
  "status": 400,
  "message": "Description de l'erreur",
  "timestamp": 1737219600000
}
```

### Exemples d'erreurs courantes

**Validation échouée** (`400 Bad Request`) :
```json
{
  "error": "Bad Request",
  "status": 400,
  "message": "Le prénom est obligatoire",
  "timestamp": 1737219600000
}
```

**Ressource introuvable** (`404 Not Found`) :
```json
{
  "error": "Not Found",
  "status": 404,
  "message": "Étudiant introuvable",
  "timestamp": 1737219600000
}
```

**Erreur serveur** (`500 Internal Server Error`) :
```json
{
  "error": "Internal Server Error",
  "status": 500,
  "message": "Une erreur inattendue s'est produite",
  "timestamp": 1737219600000
}
```

---

## 🧪 Exemples avec cURL

### Créer un étudiant

```bash
curl -X POST http://localhost:8080/internship-management/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Ahmed",
    "lastName": "Idrissi",
    "email": "a.idrissi@ueuromed.org",
    "promotion": "2024-2025"
  }'
```

### Créer un stage

```bash
curl -X POST "http://localhost:8080/internship-management/api/internships?studentId=1&companyId=1" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Stage Data Science",
    "startDate": "2026-02-01",
    "endDate": "2026-07-31",
    "description": "Analyse de données et machine learning"
  }'
```

---

<p align="center">
  <i>Documentation générée le 18 janvier 2026</i>
</p>
