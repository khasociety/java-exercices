# Jour 2 : classes, objets et encapsulation

Exercices : 6 (`Point`), 7 (`Cercle`), 9 (`CompteBancaire`), 10 (employé).
L'exercice 8 (gestion de stocks) est prévu au jour 6. Les exercices 25 et 26
du cahier sont des doublons des exercices 6 et 7.

## Ce que j'ai appris

### `this` : deux usages

- `this.x` désigne **l'objet courant**. Il lève l'ambiguïté quand un paramètre
  porte le même nom qu'un champ. Sans lui, `x = x;` affecte le paramètre à
  lui-même et le champ reste à sa valeur par défaut, sans erreur de compilation.
- `this(...)` **appelle un autre constructeur** de la même classe
  (*constructor chaining*). Il doit être la **première instruction** du
  constructeur, et les appels ne peuvent pas former de boucle.

```java
public Point(double x, double y) { this.x = x; this.y = y; }
public Point(double x, double y, byte couleur) { this(x, y); this.couleur = couleur; }
public Point() { this(0, 0); }
```

### Encapsulation

- Champs `private`, accès par getters et par des méthodes qui contrôlent les règles.
- Un champ `public` permet à n'importe quel code d'écrire `compte.solde = 1000000;`
  et de contourner toutes les règles. Avec `private`, seule la classe décide
  comment son état change.
- Pas de setter quand la valeur ne doit pas changer (ex. numéro de matricule).
- Un `setSolde` public sur un compte annulerait les contrôles de `debiter`
  et `crediter` : à ne pas fournir.

### Visibilité et packages

| Modificateur | Même classe | Même package | Autre package |
|---|---|---|---|
| `private` | oui | non | non |
| (aucun) | oui | oui | non |
| `protected` | oui | oui | sous-classes seulement |
| `public` | oui | oui | oui |

`TestPoint2` dans un autre package sert à vérifier cette table : un membre sans
modificateur y est inaccessible.

### Composition

- `Cercle` **contient** un `Point` (relation « a un »).
- Question de copie défensive : si le constructeur garde la référence du point
  reçu, l'appelant peut le modifier ensuite et changer le cercle à son insu.
  On peut copier le point dans le constructeur.

### Méthodes utiles

- `toString()` redéfinie : affichage lisible de l'objet.
- `coincide(Point autre)` renvoie un `boolean`. Comparer des `double` avec `==`
  est accepté ici, mais risqué en général (arrondis).
- `surface()` : `Math.PI * rayon * rayon`.

## Ce qui m'a bloqué
- (oublie d'importer les packeges)
- (exemple : oubli de `this.` dans un constructeur, accès refusé dans `TestPoint2`)

## Questions ouvertes

- Pourquoi `this(...)` doit-il être la première instruction ?
- Faut-il copier le `Point` dans le constructeur de `Cercle` ?
- `debiter` doit-il signaler un refus par une exception ou par un `boolean` ?

## Commits

- `ex06:` Point, TestPoint, TestPoint2
- `ex07:` Cercle
- `ex09:` CompteBancaire
- `ex10:` Employe