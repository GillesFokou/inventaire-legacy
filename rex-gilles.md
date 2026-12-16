# Retour d'expérience — TP06

**Auteur :** Gilles Adrien Fokou Touo  
**Projet :** Inventaire Legacy  
**Version préparée :** 1.0.0  
**Date :** 16 décembre 2026

## 1. Travail réalisé

Au cours de ce TP, j'ai repris un dépôt Git existant afin de le nettoyer, de corriger plusieurs défauts et de préparer une première version stable.

Les principales tâches réalisées sont :

- Audit du dépôt et identification des fichiers sensibles et temporaires.
- Suppression du fichier .env de l'ensemble de l'historique Git avec git-filter-repo.
- Création du fichier .gitignore et du modèle .env.example.
- Ajout de README.md, CONTRIBUTING.md et LICENSE.
- Publication du dépôt sur GitHub.
- Création des issues et organisation du travail avec un projet GitHub.
- Correction de la gestion des quantités dans Stock.
- Remplacement de double par BigDecimal dans les calculs financiers de Panier.
- Création de tests automatisés pour Panier et Stock.
- Résolution des conflits entre les branches arrondi et nouvelle-tva.
- Documentation des modifications dans CHANGELOG.md et journal.md.

## 2. Preuves du travail réalisé

Les principales preuves disponibles sont :

- Dépôt GitHub : https://github.com/GillesFokou/inventaire-legacy
- Issue #1 : validation des quantités dans Stock.
- Issue #2 : fiabilisation des calculs financiers avec BigDecimal.
- Issue #3 : ajout des tests automatisés.
- Pull Request #4 : correction de Stock.
- Pull Request #5 : correction des calculs financiers.
- Pull Request #6 : ajout des tests automatisés.
- Pull Request #7 : documentation de la prédiction du conflit.
- Pull Request #8 : intégration de la branche arrondi.
- Pull Request #9 : intégration de la branche nouvelle-tva.

Les Pull Requests ont été fusionnées dans main. Le travail a été réalisé individuellement ; les vérifications et revues ont donc été effectuées par moi-même, sans approbation indépendante d'un autre contributeur.

## 3. Difficultés rencontrées

Plusieurs difficultés techniques ont été rencontrées :

- L'installation et la configuration de git-filter-repo dans un environnement Python géré par MSYS2.
- L'installation du JDK 17 et la configuration de la variable PATH sous Windows.
- La protection de la branche main qui compliquait la fusion des Pull Requests dans le cadre d'un travail individuel.
- Les conflits de fusion dans src/Panier.java entre les branches arrondi, nouvelle-tva et main.
- Les problèmes d'encodage UTF-8 lors de la modification de fichiers avec PowerShell.

Ces difficultés m'ont permis de mieux comprendre la gestion de l'historique Git, les conflits de fusion et la configuration d'un environnement de développement.

## 4. Ce que je ferais différemment

Pour un prochain projet, je prendrais davantage de précautions dès le début :

- Vérifier les fichiers sensibles avant le premier push.
- Configurer immédiatement les règles .gitignore.
- Prévoir les tests automatisés dès le début du développement.
- Vérifier régulièrement la compilation après chaque modification.
- Documenter les décisions techniques au fur et à mesure.
- Prévoir un second contributeur pour bénéficier d'une véritable revue indépendante des Pull Requests.

## 5. Bilan personnel

Ce TP m'a permis de pratiquer concrètement les commandes Git, la gestion des branches, les commits, les conflits et les Pull Requests sur GitHub.

J'ai également appris à nettoyer un historique Git contenant des informations sensibles et à améliorer la qualité d'un projet Java grâce à BigDecimal et aux tests automatisés.

Cette expérience m'a permis de mieux comprendre l'importance de la traçabilité, de la documentation et de la qualité du code dans un processus DevOps.