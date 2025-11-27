# 🏋️ FitAdvisor - Plateforme de Recommandation Sportive Intelligente

FitAdvisor est une application Full Stack conçue pour accompagner les utilisateurs dans leur progression sportive grâce à un **moteur de recommandation hybride** et un suivi personnalisé.


## 🚀 Fonctionnalités Clés

### Pour l'Utilisateur
* **Recommandation Hybride (IA) :** Algorithme intelligent combinant :
    * *Filtrage Collaboratif :* Suggestions basées sur les utilisateurs similaires ("Voisins") via l'indice de Jaccard.
    * *Filtrage par Contenu :* Suggestions basées sur le profil (Objectif/Niveau) pour résoudre le "Cold Start problem".
* **Journal d'Entraînement (Timeline) :** Suivi visuel des séances passées avec feedback.
* **Système de Favoris :** Possibilité de liker des exercices pour affiner les recommandations futures.
* **Catalogue Interactif :** Recherche, filtrage et notation (5 étoiles) des exercices.

### Pour l'Administrateur (Back-Office)
* **Tableau de Bord Analytique :** Statistiques en temps réel (KPIs) sur les utilisateurs et le contenu.
* **Module "Coach" :** Création de programmes d'entraînement complets (Séries/Reps).
* **Gestion complète (CRUD) :** Administration des utilisateurs et des exercices.

## 🛠️ Stack Technique

**Backend**
* **Java 17 & Spring Boot 3** (API REST)
* **Spring Security & JWT** (Authentification Stateless & RBAC)
* **Spring Data JPA / Hibernate** (ORM)
* **MySQL 8** (Base de données)

**Frontend**
* **Angular 17+** (Architecture Standalone Components)
* **RxJS** (Programmation réactive)
* **Bootstrap 5 & CSS3** (Design responsive)
* **FontAwesome** (Iconographie)

## ⚙️ Installation et Démarrage

### Prérequis
* Node.js & Angular CLI
* Java JDK 17
* MySQL

### 1. Configuration Base de Données
Créez une base de données MySQL nommée `fitadvisor_db` et configurez vos identifiants dans `backend/src/main/resources/application.properties`.

### 2. Démarrage du Backend (Spring Boot)
```bash
cd backend
./mvnw spring-boot:run