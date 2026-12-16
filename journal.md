# Journal du TP06 — Reprendre un dépôt et livrer une version

## J1 — Audit du dépôt

### Création du dépôt
- Dépôt : inventaire-legacy
- Branche principale : main
- Hash du premier commit : 10983154d5d49638e3b5c616e51aa7ed6510ca75

### Audit initial
- Identification du fichier sensible `.env`.
- Identification des fichiers générés : `target/Panier.class` et `.depot`.
- Identification de la sauvegarde `src/Panier.java.bak`.
- Identification des améliorations nécessaires dans `Stock.java` et `Panier.java`.
- Rédaction du fichier `AUDIT.md`.

### Nettoyage de l'historique
Nettoyage effectué : `.env` a été supprimé de tout l'historique Git et sa réintroduction est empêchée par `.gitignore`.

### Nettoyage de l'historique Git
- Outil utilisé : git-filter-repo 2.47.0.
- Opération : suppression de `.env` de toutes les branches et de tous les commits.
- Résultat : 11 commits traités.
- Vérification : `git log --all --oneline -- .env` ne retourne aucun résultat.
- Vérification : `.env` n'existe plus dans le dossier de travail.
- Protection : `.gitignore` exclut `.env` et `.env.*`.
- Modèle fourni : `.env.example`, sans valeur confidentielle.
- Les branches main, arrondi, nouvelle-tva et test-marc ont été conservées.

### Prédiction du conflit Git — 16/12/2026 22:18

**Branches examinées :**
- arrondi : conserve une TVA de 20 % et ajoute un arrondi à deux décimales avec Math.round.
- nouvelle-tva : remplace le taux de TVA de 20 % par 5,5 %, sans arrondi explicite.

**Conflit prévu :**
Les deux branches modifient la méthode totalTtc() dans src/Panier.java. Un conflit est donc probable lors de leur intégration dans main, qui utilise désormais BigDecimal.

**Décision envisagée :**
Conserver BigDecimal et intégrer un arrondi à deux décimales avec RoundingMode.HALF_UP. Maintenir le taux de TVA de 20 % tant qu'aucune exigence métier ne justifie le taux de 5,5 %.

**Justification :**
Le taux de 20 % est celui déjà utilisé et documenté dans le projet. La branche nouvelle-tva ne fournit pas de justification au changement de taux. Il faut également éviter de réintroduire double dans les calculs financiers.

### Résolution effective des conflits — 16/12/2026

#### Conflit avec la branche arrondi
- Branche d'intégration : integration/arrondi.
- Conflit constaté dans src/Panier.java.
- La branche arrondi utilisait double et Math.round.
- Décision : conserver BigDecimal et RoundingMode.HALF_UP.
- Vérification : compilation et tests réussis.
- Pull Request : #8, fusionnée dans main.

#### Conflit avec la branche nouvelle-tva
- Branche d'intégration : integration/nouvelle-tva.
- Conflit constaté dans src/Panier.java.
- La branche nouvelle-tva proposait une TVA de 5,5 % et utilisait double.
- Décision : conserver BigDecimal, la TVA de 20 % et RoundingMode.HALF_UP.
- Justification : aucune exigence métier ne justifiait le changement de taux.
- Vérification : compilation et tests réussis.
- Pull Request : #9, fusionnée dans main.

#### Bilan
- Les deux conflits ont été résolus et documentés dans leurs Pull Requests.
- Les deux Pull Requests ont été fusionnées dans main.
- La branche main locale a été synchronisée avec origin/main.
- Le dépôt est propre après synchronisation.