# TP Java : Programmation orientée objet

**Classe, héritage et polymorphisme : application pédagogique simple**

TP de Programmation Orientée Objet en Java qui modélise les personnes d'un établissement (étudiants et enseignants). Chaque personne a un nom, un prénom et un email, mais affiche ses informations selon son rôle.

| | |
|---|---|
| **Auteur** | Ajimi Tasnim |
| **Groupe** | 2ème  année Licence informatique de Gestion |
| **Niveau** | Débutant |
| **Outils** | IntelliJ IDEA, JDK 17 ou supérieur, Maven |

## Objectifs

- Définir une classe avec attributs, constructeur, getters et méthodes
- Utiliser l'héritage (`extends`, `super`)
- Redéfinir des méthodes (`@Override`) et exploiter le polymorphisme
- Utiliser une classe abstraite
- Créer un projet Java, l'exécuter et le publier sur GitHub

## Structure du projet

```
TP_Ecole_AjimiTasnim/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── ecole/
                ├── Personne.java     # Classe abstraite
                ├── Etudiant.java     # Hérite de Personne
                ├── Enseignant.java   # Hérite de Personne
                ├── Cours.java        # Bonus : cours et meilleur étudiant
                └── Main.java         # Programme principal
```

## Diagramme de classes

```
          Personne (abstraite)
        - nom, prenom, email
        + getRole() : String   (abstraite)
        + afficherInfos()
             ^                 ^
             |                 |
        Etudiant           Enseignant
     - matricule          - specialite
     - notes[]            - nbHeures
     + ajouterNote()      + getRole()
     + calculerMoyenne()  + afficherInfos()
     + getRole()
     + afficherInfos()

        Cours
     - intitule
     - enseignant : Enseignant
     - liste : List<Etudiant>
     + afficherMeilleur()
```

## Description des classes

- **`Personne`** (abstraite) : attributs privés `nom`, `prenom`, `email`, constructeur, getters, méthode abstraite `getRole()` et méthode `afficherInfos()` qui affiche le rôle, le nom, le prénom et l'email.
- **`Etudiant`** : ajoute un `matricule` et un tableau de notes (4 notes maximum). Méthodes `ajouterNote(double)` et `calculerMoyenne()`. Redéfinit `getRole()` et `afficherInfos()` (appel de `super.afficherInfos()`, puis affichage du matricule et des notes).
- **`Enseignant`** : ajoute une `specialite` et un nombre d'heures `nbHeures`. Redéfinit `getRole()` et `afficherInfos()`.
- **`Cours`** (bonus) : possède un intitulé, un enseignant responsable et une liste d'étudiants inscrits. La méthode `afficherMeilleur()` affiche l'étudiant ayant la meilleure moyenne.
- **`Main`** : crée 2 étudiants et 2 enseignants, leur ajoute des notes, les range dans un tableau `Personne[]` et appelle `afficherInfos()` sur chaque élément. Crée ensuite un cours et affiche son meilleur étudiant.

## Concepts illustrés

| Concept | Où le voir |
|---|---|
| Classe abstraite | `Personne` et sa méthode abstraite `getRole()` |
| Héritage | `Etudiant` et `Enseignant` étendent `Personne` |
| Redéfinition (`@Override`) | `getRole()` et `afficherInfos()` dans les sous-classes |
| `super` | `super(nom, prenom, email)` et `super.afficherInfos()` |
| Polymorphisme | Tableau `Personne[]` dans `Main` |

## Exécution

### Avec IntelliJ IDEA
1. Cloner le dépôt : `git clone https://github.com/<votre-pseudo>/TP-Java-Ecole.git`
2. Ouvrir le dossier du projet dans IntelliJ (il sera reconnu comme projet Maven)
3. Lancer la méthode `main` de la classe `ecole.Main`

### En ligne de commande
```bash
mvn compile
java -cp target/classes ecole.Main
```

## Exemple de sortie

```
Role: Etudiant
Nom: Amri
Prenom: Ahmed
Email: ahmedamri@gmail.com
Matricule: et001
Notes: [17.0, 11.5, 10.0, 17.5]
------------------------------
Role: Etudiant
Nom: Kemel
Prenom: Arij
Email: arijkemel@gmail.com
Matricule: et002
Notes: [16.0, 14.75, 18.25, 17.5]
------------------------------
Role: Enseignant
Nom: Khaldi
Prenom: Semeh
Email: samehkhali@gmail.com
Specialite: Analyse
Nombre d'heures de travail: 15
------------------------------
Role: Enseignant
Nom: Racched
Prenom: Khalil
Email: khalilracghed@gmail.com
Specialite: Java
Nombre d'heures de travail: 16
------------------------------
Meilleur étudiant : Kemel Arij
Moyenne : 16.625
```

## Pourquoi le résultat diffère-t-il alors que le type déclaré est `Personne` ?

Le type déclaré (`Personne`) ne fixe que les méthodes accessibles à la compilation. À l'exécution, Java appelle la version de la méthode correspondant au type réel de l'objet (`Etudiant` ou `Enseignant`) : c'est la liaison dynamique. Ainsi, un même appel `p[i].afficherInfos()` produit un affichage différent selon le rôle de chaque personne : c'est le polymorphisme.