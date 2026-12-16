# Audit du dépôt inventaire-legacy

## 1. Fichiers sensibles

- Fichier : `.env`
- Problème : contient une clé API et une URL de service de paiement.
- Risque : exposition d'informations confidentielles.
- Action : supprimer `.env` de tout l'historique Git, l'ajouter au `.gitignore` et fournir un fichier `.env.example` sans valeur confidentielle.

## 2. Fichiers générés

- Fichier : `target/Panier.class`
- Problème : fichier compilé suivi par Git.
- Risque : pollution du dépôt avec des fichiers générés et dépendants de l'environnement.
- Action : retirer `target/` du suivi Git et l'ajouter au `.gitignore`.

- Fichier : `.depot`
- Problème : contient une métadonnée de build.
- Risque : présence d'un fichier généré sans intérêt pour les utilisateurs du projet.
- Action : retirer ce fichier du dépôt.

## 3. Fichiers inutiles ou temporaires

- Fichier : `src/Panier.java.bak`
- Problème : copie de sauvegarde du code source.
- Risque : confusion sur la version à maintenir.
- Action : supprimer cette copie.

- Fichier : `notes.txt`
- Problème : contient des notes de travail temporaires.
- Risque : mélange entre notes personnelles et documentation officielle.
- Action : intégrer les informations utiles dans la documentation puis supprimer ce fichier.

## 4. Défauts potentiels du code

- Fichier : `src/Stock.java`
- Problème : les méthodes de gestion du stock ne contrôlent pas explicitement les quantités négatives.
- Risque : incohérences dans les quantités enregistrées.
- Action : ajouter des validations et des tests.

- Fichier : `src/Panier.java`
- Problème : le taux de TVA est codé en dur à 20 %.
- Risque : difficulté à faire évoluer le taux et à garantir sa conformité aux règles métier.
- Action : vérifier la règle métier et traiter l'évolution du taux dans une branche dédiée.

## 5. Documentation et organisation

- Problème : absence de README, CONTRIBUTING, LICENSE et .gitignore.
- Risque : manque d'informations pour comprendre, utiliser et contribuer au projet.
- Action : ajouter ces fichiers avant la publication.

## 6. Si le dépôt avait déjà été public

Supprimer le secret de l'historique Git ne suffirait pas. Il faudrait également révoquer ou renouveler immédiatement la clé API, prévenir les personnes concernées, vérifier les journaux d'utilisation du service et informer les collaborateurs qu'ils doivent récupérer la nouvelle version de l'historique.

## 7. Conclusion

Le dépôt nécessite un nettoyage de son historique, l'exclusion des fichiers sensibles et générés, une amélioration de la validation des données et l'ajout d'une documentation de base avant sa publication.

### Imprécision des calculs financiers dans `src/Panier.java`

**Problème constaté :** La classe `Panier` utilise le type `double` pour calculer le montant TTC. Ce type peut produire des imprécisions lors des calculs décimaux. Par exemple, l'exécution du programme affiche `18.599999999999998` au lieu de `18.6`.

**Conséquence :** Ces imprécisions peuvent entraîner des erreurs dans les montants financiers affichés ou enregistrés.

**Action recommandée :** Remplacer le type `double` par `BigDecimal` pour effectuer les calculs financiers avec une meilleure précision. Utiliser notamment `BigDecimal` avec `RoundingMode` pour maîtriser les règles d'arrondi.
