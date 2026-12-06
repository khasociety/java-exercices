# java-exercices

Parcours d'apprentissage de Java en 15 jours : 54 exercices et 4 TP du cahier
d'exercices (UCAD, J. Ndong). Environnement : Fedora, JDK 21, VS Code, Git/GitHub.

## Prérequis

    sudo dnf install java-21-openjdk-devel git

## Compiler et exécuter

Depuis la racine du dépôt :

    javac -d out $(find src -name "*.java")
    java -cp out jour01.ex01.SommeArgs 24 18

## Organisation

- Un package par exercice : `src/jourNN/exNN/`
- Une branche par jour (`jour01-bases`, ...) fusionnée dans `main` par Pull Request
- Convention de commits : `exNN:`, `fix:`, `refactor:`, `docs:`
- Notes d'apprentissage quotidiennes dans `docs/`

## Progression

| Jour | Thème | Exercices | État |
|------|-------|-----------|------|
| 1 | Bases : args, boucles, conditions | 1 à 5 | terminé |
| 2 | Classes et objets, encapsulation | 6, 7, 9, 10 | Terminer|
| 3 | Chaînes de caractères | 11 à 18 | à faire |
| 4 | Tableaux et tris | 19 à 24 | à faire |
| 5 | Tableaux 2D, répertoire | 27 à 29 | à faire |
| 6 | Constructeurs chaînés, étudiants | 30 à 33, 8 | à faire |
| 7 | BigInteger, equals | 34, 35, 37, 39 | à faire |
| 8 | Héritage, polymorphisme | 36, 38, 44 à 46 | à faire |
| 9 | Exceptions, ArrayList | 40 à 43, 47 à 50 | à faire |
| 10 | Threads | 51 à 54 | à faire |
| 11 | Fichiers (I/O) | TP I/O | à faire |
| 12 | Swing | TP I/O (interface) | à faire |
| 13 | Collections, JDBC (début) | TP Collections | à faire |
| 14 | JDBC | TP JDBC | à faire |
| 15 | Révision | rattrapage | à faire |

## Jour 1 : exercices

| Ex | Classe(s) | Notion |
|----|-----------|--------|
| 1 | `SommeArgs` | arguments de `main`, `parseInt`, `System.err` |
| 2 | `DessineTriangle`, `TestTriangle` | boucles imbriquées, 3 essais max |
| 3 | `SerieHarmonique`, `TestSerieHarmonique` | division flottante, 5 essais max |
| 4 | `EquationSecondDegre`, `TestEquation` | discriminant, cas `a = 0` |
| 5 | `Factoriel`, `TestFactoriel` | `long`, bornes 0 à 20 |
