# Guide de contribution

Merci de contribuer au projet Inventaire Legacy.

## 1. Prérequis

Avant de commencer, assurez-vous de disposer de :
- Git.
- JDK 17 ou supérieur.

## 2. Récupérer le projet

Clonez le dépôt :

```bash
git clone <URL_DU_DEPOT>
cd inventaire-legacy
```

## 3. Créer une branche

Ne travaillez pas directement sur `main`.

Créez une branche dédiée à votre modification :

```bash
git switch -c type/description
```

Exemple :

```bash
git switch -c fix/validation-stock
```

## 4. Effectuer les modifications

- Respectez le style du code Java existant.
- Privilégiez des modifications simples et ciblées.
- Ajoutez ou mettez à jour les tests lorsque cela est possible.
- Ne publiez jamais de secrets ou de fichiers `.env`.

## 5. Vérifier la compilation

Depuis la racine du projet :

```bash
javac -d target src/*.java
```

Vérifiez que la compilation ne produit aucune erreur.

## 6. Enregistrer les modifications

Utilisez des messages de commit clairs :

```bash
git add .
git commit -m "fix: valider les quantités de stock"
```

## 7. Proposer une Pull Request

- Poussez votre branche sur le dépôt distant.
- Ouvrez une Pull Request vers `main`.
- Décrivez les modifications apportées.
- Indiquez les vérifications et tests réalisés.
- Attendez la revue et l'approbation avant la fusion.

## 8. Règles importantes

- Ne poussez jamais directement sur `main`.
- Ne versionnez pas les fichiers contenant des secrets.
- Gardez les Pull Requests ciblées et faciles à relire.
