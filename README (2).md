# 🎯 Jeu du nombre mystère

Petit jeu en console écrit en **Java** : l'ordinateur choisit un nombre au hasard entre 1 et 100, et le joueur doit le deviner. À chaque proposition, le programme indique si le nombre est trop petit ou trop grand.

C'est mon premier projet en Java, réalisé pour pratiquer les bases du langage.

## ✨ Fonctionnalités

- Nombre mystère tiré au hasard entre 1 et 100
- Indices « Trop petit ! » / « Trop grand ! »
- Compteur d'essais
- Vérification de la saisie (le programme ne plante pas si on tape une lettre)
- Possibilité de rejouer

## 🧠 Ce que j'ai appris

- Lire une saisie clavier avec `Scanner`
- Générer un nombre aléatoire avec `Math.random()`
- Utiliser les boucles `while` et les conditions `if / else`
- Découper le code en méthodes et utiliser des constantes

## ▶️ Lancer le jeu

Il faut avoir **Java** installé (version 11 ou plus).

```bash
java NombreMystere.java
```

## 📸 Aperçu

```
Bienvenue dans le jeu du nombre mystère !
J'ai choisi un nombre entre 1 et 100. À vous de le trouver !
Entrez un nombre : 50
Trop grand !
Entrez un nombre : 25
Trop petit !
Entrez un nombre : 37
Bravo ! Vous avez trouvé en 3 essai(s).
Voulez-vous rejouer ? (o/n) : n
Merci d'avoir joué, à bientôt !
```
