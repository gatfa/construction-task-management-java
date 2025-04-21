# Projet3_Partie_1:  Système de gestion des tâches pour les entreprises de construction

## Description du projet
Le projet Projet3_Partie_1 est un système de gestion de tâches pour des projets de construction. Il utilise divers design patterns pour gérer des tâches principales, sous-tâches, et calculer l'avancement et le score des tâches dans un environnement de gestion de projet de construction. L'application est conçue pour gérer une hiérarchie de tâches avec différents états (Planned, In Progress, Done) et des rôles différents pour les utilisateurs (Administrateurs, Membres).

## Fonctionnalités principales
Gestion des tâches et sous-tâches : Chaque tâche principale peut avoir des sous-tâches, et ces sous-tâches peuvent avoir un état distinct.

Calcul dynamique du score et de l'avancement : Le score de chaque tâche est calculé en fonction de ses sous-tâches et de leur état.

Gestion des états des tâches : Le passage d'une tâche à l'état DONE déclenche automatiquement la création et l'activation de la tâche suivante dans la séquence.


## Classes principales

- **Membre** : Peut emprunter, retourner des outils, et chercher un outil. Il peut aussi ajouter,commencer et terminer une tâche 
- **Administrateur** : Gère les employés, les bénévoles et les outils.
- **Employe** : Peut emprunter, retourner et consulter la disponibilité des outils.
- **Benevole** : Peut emprunter, retourner et consulter la disponibilité des outils.
- **Tache** : Représente une tâche avec ses détails, son état (en cours, terminée) et les outils qui y sont associés.
- **Outils** : Représente un outil avec son état de disponibilité, son historique et les membres qui l'ont utilisé.
- **Organisation** : Contient la liste des utilisateurs et des outils.
- **Historique** : Enregistre l'utilisation d'un outil par un utilisateur.
- **Evaluation_Taches** : Représente les évaluations des tâches effectuées par les membres.
- **Rapport_Taches** : Permet de gérer les rapports associés aux tâches (incluant les commentaires).
- **TacheComponent** : Interface commune pour toutes les tâches.
- **TacheComposite** : Une tâche qui peut contenir d'autres tâches (composite).
- **TacheFeuille** : Une tâche simple sans sous-tâches.
- **EtatTache** : Enum pour représenter l'état d'une tâche (`PLANNED`, `IN_PROGRESS`, `DONE`).
- **TypeTache** : Enum pour définir le type de construction (`BASIC`, `PROFESSIONNEL`).
- **TacheSequenceFactory** : Classe utilitaire pour créer la séquence principale de tâches.


## Technologies

- **Langage** : Java (JDK 23).
- **Interface utilisateur** : Ligne de commande.
- **Système de versionnement** : Git et GitLab.

## Installation et exécution

### 1. Prérequis :
installé les outils suivants :
- Java JDK 23.
- Visual Studio Code ou un autre IDE compatible avec Java.

### 2. Cloner le dépôt :
Clonez le projet à l'aide de la commande suivante :

bash
$git clone https://gitlab.info.uqam.ca/griou.lamia/projet3_partie_1.git

## Interaction avec l'application


** Affichage de menu 

  === MENU ===
  1. Voir score et avancement global.
  2. Lister toutes les tâches
  3. Marquer une sous-tâche comme terminée
  4. Ajouter une sous-tâche
  5. Afficher score d'une tache
  6. Afficher l'avancement d'une tache
  7. consulter tache
  0. Quitter

![Menu.](./gestiondestaches/src/main/ressources/imagesTests/Menu.png)
 
Le système permet de :

![Ajouter sous tache a tâches.](./gestiondestaches/src/main/ressources/imagesTests/AjouterSousTache.jpg)

![choisissez un type pour une tache.](./gestiondestaches/src/main/ressources/imagesTests/choisissezTypeTache.jpg)

![voir l'avancement d'une tache.](./gestiondestaches/src/main/ressources/imagesTests/voirAvancementTache.jpg)

![voir le score et l'avancement global.](./gestiondestaches/src/main/ressources/imagesTests/VoirScoreEtAvancementGlobal.jpg)


## Licence 
Ce projet est sous licence MIT.

## Auteurs
- Lamia Griou
- Azza Gatfa
