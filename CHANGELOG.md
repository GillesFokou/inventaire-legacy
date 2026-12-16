# Changelog

Toutes les modifications notables du projet sont documentées dans ce fichier.

## [1.0.0] - 2026-12-16

### Ajouté
- Documentation du projet dans README.md.
- Guide de contribution dans CONTRIBUTING.md.
- Licence MIT.
- Modèle de configuration .env.example.
- Tests automatisés pour Panier et Stock.

### Modifié
- Remplacement de double par BigDecimal pour les calculs financiers.
- Arrondi des montants TTC à deux décimales avec RoundingMode.HALF_UP.

### Corrigé
- Refus des quantités négatives dans Stock.
- Suppression du fichier .env de l'historique Git.
- Suppression des fichiers générés et temporaires.
- Ajout des règles .gitignore pour protéger les fichiers sensibles et générés.