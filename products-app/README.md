RAPPORT DE PROJET
UNIVERSITÉ

ENSET Mohammedia

MODULE

Développement d’une application Web JEE avec Spring Boot, Spring Data JPA, Hibernate, Thymeleaf et Spring Security

RÉALISÉ PAR

Bouchra Rafik

ENCADRÉ PAR

Mohamed Youssfi

TITRE DU PROJET

Application de gestion des produits avec Spring Boot (API REST + interface web)

OBJECTIF DU PROJET

L’objectif de ce projet est de concevoir et développer une application web complète basée sur Spring Boot permettant la gestion des produits.

L’application permet de :

créer, modifier, supprimer et afficher des produits
exposer une API REST
appliquer la validation des données
utiliser les DTO pour structurer les réponses
ajouter une fonctionnalité de recherche
créer une interface web avec Thymeleaf
TECHNOLOGIES UTILISÉES
Spring Boot
Spring Web
Spring Data JPA
Hibernate
Thymeleaf
Spring Validation
Spring Security
MySQL / H2
Bootstrap
ARCHITECTURE DE L’APPLICATION

L’application suit une architecture en couches :

Controller : gestion des requêtes HTTP
Repository : accès aux données
Entity : modèle de données
DTO : transfert des données
View : interface Thymeleaf
STRUCTURE DU PROJET

Le projet est organisé comme suit :

controllers
entities
repositories
dto
config
templates
PARTIE 1 : CRÉATION DE L’ENTITÉ PRODUCT

L’entité Product représente les données stockées dans la base de données. Elle contient les attributs principaux : id, name, price et quantity.

Cette entité est gérée par JPA et Hibernate.

PARTIE 2 : CRÉATION DE L’API REST

Une API REST a été développée pour gérer les produits.

Les endpoints sont :

GET /products : afficher tous les produits
GET /products/{id} : afficher un produit par ID
POST /products : ajouter un produit
PUT /products/{id} : modifier un produit
DELETE /products/{id} : supprimer un produit
PARTIE 3 : VALIDATION DES DONNÉES

La validation des données a été ajoutée afin de sécuriser les entrées utilisateur.

Les annotations utilisées sont :

@NotNull
@Min
@Valid

En cas de données invalides, une erreur HTTP 400 est retournée automatiquement.

PARTIE 4 : UTILISATION DES DTO

Les DTO (Data Transfer Object) sont utilisés pour transférer les données entre les couches de l’application sans exposer directement les entités.

Cela permet :

une meilleure sécurité
une séparation des responsabilités
un code plus propre et maintenable
PARTIE 5 : RECHERCHE DES PRODUITS

Une fonctionnalité de recherche a été ajoutée permettant de filtrer les produits par nom.

Endpoint utilisé :
/products/search?keyword=

PARTIE 6 : INTERFACE THYMELEAF

Une interface web a été développée avec Thymeleaf permettant :

l’affichage des produits dans un tableau
l’ajout d’un produit via un formulaire
la suppression d’un produit

L’interface utilise également Bootstrap pour l’amélioration du design.

PARTIE 7 : SPRING SECURITY

Spring Security a été intégré dans le projet. Pendant le développement, la sécurité a été désactivée afin de faciliter les tests des endpoints REST.

CONCLUSION

Ce projet a permis de développer une application complète basée sur Spring Boot.

Il a permis de maîtriser :

le développement d’une API REST
la gestion des données avec Spring Data JPA
la validation des données utilisateur
l’utilisation des DTO
la création d’une interface web avec Thymeleaf

Ce projet constitue une base solide pour le développement d’applications web professionnelles en Java Spring.