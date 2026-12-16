# Inventaire Legacy

## 1. Présentation

Inventaire Legacy est une application Java simple permettant de manipuler un panier d'achat et de gérer une quantité de stock.

Ce projet constitue une base de travail pour une application de gestion d'inventaire.

## 2. Fonctionnalités

### Gestion du panier

La classe `Panier` permet de :
- Ajouter des prix hors taxes au panier.
- Calculer le montant total TTC.
- Appliquer un taux de TVA fixe de 20 %.

### Gestion du stock

La classe `Stock` permet de :
- Ajouter des quantités au stock avec `entrer(int n)`.
- Retirer des quantités avec `sortir(int n)`.
- Consulter la quantité disponible avec `quantite()`.
- Empêcher le retrait d'une quantité supérieure au stock disponible.

## 3. Prérequis

- Java Development Kit (JDK) 17 ou supérieur.
- Git pour récupérer et gérer le projet.

Vérifier l'installation de Java :

```bash
java -version
javac -version
```

## 4. Structure du projet

```text
inventaire-legacy/
├── src/
│   ├── Panier.java
│   └── Stock.java
├── .env.example
├── .gitignore
├── AUDIT.md
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## 5. Configuration

Le fichier `.env.example` fournit un modèle de variables de configuration :

- `PAIEMENT_API_URL`
- `PAIEMENT_API_KEY`

Pour préparer une configuration locale, copier ce fichier sous le nom `.env` et renseigner les valeurs nécessaires.

Le fichier `.env` est exclu du suivi Git afin de ne pas publier de données confidentielles.

Remarque : le code Java actuel ne charge pas encore ces variables d'environnement et ne réalise pas d'intégration effective avec une API de paiement.

## 6. Compilation

Depuis la racine du projet, exécuter :

```bash
javac -d target src/*.java
```

Les fichiers compilés seront placés dans le répertoire `target/`.

## 7. Exécution

La classe principale est `Panier`.

Après compilation, exécuter :

```bash
java -cp target Panier
```

Le programme ajoute deux montants hors taxes (10 € et 5,50 €), puis affiche le total TTC.

Résultat attendu :

```text
18.6
```

## 8. Limites connues

- Le taux de TVA est actuellement fixé à 20 % dans le code.
- La validation des quantités négatives doit être améliorée dans la classe `Stock`.
- Aucun système de tests automatisés n'est encore fourni.
- La gestion du paiement n'est pas encore implémentée.

## 9. Version

Version préparée : **1.0.0**.
