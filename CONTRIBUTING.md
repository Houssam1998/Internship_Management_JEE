# 📘 Guide de Contribution

Merci de votre intérêt pour contribuer au projet **Internship Management System** ! Ce guide vous aidera à comprendre comment participer efficacement au développement.

---

## 📋 Table des matières

1. [Code de conduite](#code-de-conduite)
2. [Comment contribuer](#comment-contribuer)
3. [Configuration de l'environnement](#configuration-de-lenvironnement)
4. [Standards de code](#standards-de-code)
5. [Processus de Pull Request](#processus-de-pull-request)
6. [Signalement de bugs](#signalement-de-bugs)

---

## 📜 Code de conduite

Ce projet adhère au [Contributor Covenant](https://www.contributor-covenant.org/). En participant, vous vous engagez à respecter ce code.

### Nos engagements

- Créer un environnement ouvert et accueillant
- Respecter les différences d'opinion et d'expérience
- Accepter gracieusement les critiques constructives
- Se concentrer sur ce qui est le mieux pour la communauté

---

## 🤝 Comment contribuer

### Types de contributions acceptées

- 🐛 **Correction de bugs** : Signaler et/ou corriger des bugs
- ✨ **Nouvelles fonctionnalités** : Proposer et implémenter de nouvelles features
- 📖 **Documentation** : Améliorer la documentation existante
- 🧪 **Tests** : Ajouter des tests unitaires ou d'intégration
- 🎨 **Refactoring** : Améliorer la qualité du code

### Étapes pour contribuer

1. **Fork** le dépôt sur GitHub
2. **Clone** votre fork localement
3. Créez une **branche** pour votre contribution
4. Faites vos **modifications**
5. **Committez** avec des messages clairs
6. **Push** vers votre fork
7. Ouvrez une **Pull Request**

---

## ⚙ Configuration de l'environnement

### Prérequis

```bash
# Vérifier Java 19+
java -version

# Vérifier Maven
mvn -version

# Vérifier Git
git --version
```

### Installation

```bash
# Cloner votre fork
git clone https://github.com/VOTRE_USERNAME/Internship_Management_JEE.git
cd Internship_Management_JEE

# Ajouter le remote upstream
git remote add upstream https://github.com/Houssam1998/Internship_Management_JEE.git

# Compiler le projet
./mvnw clean compile

# Vérifier les tests
./mvnw test
```

---

## 📐 Standards de code

### Conventions Java

- **Nommage** : CamelCase pour les classes, lowerCamelCase pour les méthodes/variables
- **Indentation** : 4 espaces (pas de tabulations)
- **Longueur de ligne** : Maximum 120 caractères
- **Encodage** : UTF-8

### Structure des classes

```java
package com.school.internship.layer;

import external.packages.*;
import java.util.*;

/**
 * Description Javadoc de la classe.
 * 
 * @author Votre Nom
 * @version 1.0
 * @since 2026-01-18
 */
@Annotation
public class MaClasse {
    
    // 1. Constantes
    private static final String CONSTANTE = "valeur";
    
    // 2. Attributs d'instance
    @Inject
    private DependanceService service;
    
    // 3. Constructeurs
    public MaClasse() {}
    
    // 4. Méthodes publiques
    public void methodePublique() {
        // ...
    }
    
    // 5. Méthodes privées
    private void methodePrivee() {
        // ...
    }
}
```

### Documentation Javadoc

Toutes les classes publiques et méthodes doivent avoir une Javadoc :

```java
/**
 * Crée un nouveau stage dans le système.
 * 
 * <p>La méthode valide les dates et associe l'étudiant et l'entreprise.</p>
 * 
 * @param internship Le stage à créer
 * @param studentId  L'ID de l'étudiant
 * @param companyId  L'ID de l'entreprise
 * @return Le stage créé avec son ID
 * @throws IllegalArgumentException si les dates sont invalides
 */
public Internship createInternship(Internship internship, Long studentId, Long companyId) {
    // ...
}
```

### Messages de commit

Format : `type(scope): description`

Types autorisés :
- `feat`: Nouvelle fonctionnalité
- `fix`: Correction de bug
- `docs`: Documentation
- `style`: Formatage (sans changement de code)
- `refactor`: Refactoring
- `test`: Ajout de tests
- `chore`: Maintenance

Exemples :
```
feat(student): add search by email endpoint
fix(internship): validate end date after start date
docs(readme): update installation instructions
```

---

## 🔀 Processus de Pull Request

### Avant de soumettre

- [ ] Le code compile sans erreurs (`./mvnw compile`)
- [ ] Tous les tests passent (`./mvnw test`)
- [ ] La Javadoc est à jour
- [ ] Les conventions de code sont respectées
- [ ] Les commits suivent le format requis

### Template de Pull Request

```markdown
## Description
Brève description des changements.

## Type de changement
- [ ] Bug fix
- [ ] Nouvelle fonctionnalité
- [ ] Breaking change
- [ ] Documentation

## Comment tester
1. Étape 1
2. Étape 2

## Checklist
- [ ] Mon code suit les conventions du projet
- [ ] J'ai ajouté des tests
- [ ] La documentation est à jour
```

---

## 🐛 Signalement de bugs

### Avant de signaler

1. Vérifiez que le bug n'est pas déjà signalé
2. Vérifiez que vous utilisez la dernière version

### Template de bug report

```markdown
## Description
Description claire du bug.

## Étapes pour reproduire
1. Aller à '...'
2. Cliquer sur '...'
3. Voir l'erreur

## Comportement attendu
Ce qui devrait se passer.

## Comportement observé
Ce qui se passe réellement.

## Environnement
- OS: [ex: Windows 11]
- Java: [ex: 19.0.1]
- Serveur: [ex: WildFly 27]

## Logs/Screenshots
Si applicable.
```

---

## 📞 Contact

Pour toute question, ouvrez une issue sur GitHub ou contactez les mainteneurs.

---

<p align="center">
  <i>Merci pour votre contribution ! 🙏</i>
</p>
