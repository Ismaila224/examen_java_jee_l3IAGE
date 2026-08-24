# Exemen java jee L3IAGE 

Projet d'examen : application web de gestion d'une institution de micro finance.

## Présentation:
Lampy Micro Bank Manager est une application web de gestion qui permet aux utilisateurs authentifiés de gérer les clients, les comptes bancaires et les opérations financières telles que les dépôts, les retraits et les virements.

## Stack

- Java 21
- Jakarta EE
- Jakarta Servlet
- JSP / JSTL
- JPA / Hibernate
- EntityManager
- PostgreSQL
- Maven
- Apache Tomcat 10
- Bootstrap 5
- OpenPDF
- Architecture MVC : Servlet -> Service -> DAO -> JPA

## Fonctionnalités

### Authentification

- Connexion utilisateur
- Déconnexion
- Gestion de session avec `HttpSession`
- Protection des pages avec `AuthFilter`

### Gestion des clients

- Ajouter un client
- Modifier un client
- Consulter un client
- Supprimer un client
- Rechercher un client
- Pagination des clients

### Gestion des comptes

- Ouvrir un compte
- Associer un compte à un client
- Générer automatiquement un numéro de compte
- Consulter les détails d'un compte
- Modifier le type du compte
- Modifier le statut du compte
- Consulter le solde
- Consulter l'historique des opérations

Types de comptes :

- `COURANT`
- `EPARGNE`

Statuts :

- `ACTIF`
- `BLOQUE`
- `CLOTURE`

### Opérations bancaires

- Dépôt
- Retrait
- Virement

Le dépôt vérifie que le compte est actif et que le montant est supérieur à zéro.

Le retrait vérifie que le compte est actif, que le montant est valide et que le solde est suffisant.

Le virement vérifie que les deux comptes sont différents et actifs et que le compte source possède un solde suffisant.

Les opérations financières sont réalisées avec des transactions JPA afin de garantir la cohérence des données.

### Historique des opérations

- Historique des opérations d'un compte
- Recherche
- Filtrage par type
- Pagination
- Consultation des détails
- Affichage de la date, référence, type, montant et description

Types d'opérations :

- `DEPOT`
- `RETRAIT`
- `VIREMENT`

### Export

- Export de l'historique au format CSV
- Génération d'un relevé de compte au format PDF

Le relevé PDF contient les informations principales du compte ainsi que la liste des opérations et les totaux correspondants.

### Tableau de bord

Le tableau de bord permet d'avoir une vue rapide sur l'application avec notamment :

- nombre total de clients ;
- nombre total de comptes ;
- accès aux opérations ;
- accès aux principales fonctionnalités.

## Architecture

Le projet utilise une architecture MVC en couches :

Navigateur -> Servlet -> Service -> DAO -> JPA / EntityManager -> PostgreSQL

## Presentation

Connexion -> Dashboard -> Création d'un client -> Ouverture d'un compte ->Dépôt -> Retrait ->Ouverture d'un deuxième compte -> Virement -> Historique -> Recherche / Filtre -> Pagination -> Relevé PDF -> Export CSV

## Difficultés rencontrées

### 1. Gestion des relations entre les entités JPA

Une des premières difficultés rencontrées était la gestion des relations entre les différentes entités. Un client peut avoir plusieurs comptes et un compte peut avoir plusieurs opérations. Il fallait donc bien utiliser les annotations JPA comme `@OneToMany` et `@ManyToOne`.

j'ai également eu des problèmes lors de l'affichage des informations du client à partir d'un compte. Certaines relations étaient chargées en `LAZY`, ce qui provoquait une erreur `LazyInitializationException` lorsque la JSP essayait d'accéder au client alors que la session JPA était déjà fermée.

Pour résoudre le problème, j'ai adapté certaines requêtes DAO avec `JOIN FETCH` afin de charger les informations nécessaires avant de les envoyer à la JSP.

### 2. Opérations financières
La gestion des dépôts, retraits et virements demandait plusieurs vérifications, notamment le solde disponible et le statut du compte. Pour les virements, j'ai utilisé les transactions JPA afin de garantir la cohérence des deux comptes.

### 3. JSP et JSTL
j'ai rencontré des erreurs avec certaines balises JSTL et les directives JSP. Après plusieurs corrections, j'ai adapté les pages pour respecter la syntaxe attendue par Tomcat.

### 4. PDF et CSV
La génération du PDF et l'export CSV ont également demandé quelques ajustements pour récupérer correctement les informations du compte et de ses opérations.
    
