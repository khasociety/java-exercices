# Jour 1 : bases

## Ce que j'ai appris

- **Arguments de `main`** : `String[] args` contient ce qui est tapé après le nom
  de la classe. Tout arrive en `String`, d'où `Integer.parseInt`.
- **`System.err`** pour les erreurs et `System.exit(1)` pour signaler un échec
  au système (`return` renvoie 0, donc « succès »).
- **Saisie robuste** : lire avec `nextLine()` puis convertir dans un
  `try/catch (NumberFormatException)`. `nextInt()` plante sur `abc` et laisse
  un retour à la ligne dans le tampon.
- **`Scanner` fermé** avec `try-with-resources`.
- **Off-by-one** : pour N essais en partant de 1, on écrit `essai <= N`.
  Avec `<`, on n'en a que N-1.
- **Division entière** : `1/2` vaut `0` entre deux `int`. Il faut `1.0/2`.
- **Piège de `+=`** : `somme += 1.0 / i` avec `int somme` compile, car `+=`
  contient un cast implicite vers `int`. Le résultat est tronqué en silence.
- **Séparer calcul et affichage** : chaque classe a une seule responsabilité.
- **Encapsulation** : méthodes internes en `private`, constantes en
  `static final` plutôt que nombres magiques.
- **Hiérarchie** : `NumberFormatException` hérite de `IllegalArgumentException`.
- **Flottants** : `==` sur des `double` est risqué à cause des arrondis
  (`0.1 + 0.2 != 0.3`). Un epsilon est la solution robuste.

## Ce qui m'a bloqué

- Push refusé : `Permission denied (publickey)`, puis `Repository not found`.
  Cause : clé SSH non ajoutée sur GitHub, puis dépôt pas encore créé.
- Fichier `.gitignore` corrompu (`db.propertiesgit`) par une commande tapée
  dans l'éditeur.
- Nom de classe différent de l'énoncé (`SommeArg` au lieu de `SommeArgs`).
- Boucle de saisie sans compteur d'essais (ex. 2).

## Questions ouvertes

- Pourquoi `somme += x` compile-t-il alors que `somme = somme + x` est refusé ?
- Pourquoi `-0.0` peut-il s'afficher, et que valent `0.0` et `-0.0` pour `==`
  et pour `Double.equals` ?
- Pourquoi `Math.multiplyExact` est-il préférable à `*` pour le factoriel ?