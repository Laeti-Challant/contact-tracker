---
paths:
  - "**/*.java"
---

# Conventions Java

- Pas d'abréviation dans les noms (`organization`, pas `org` ; `repository`, pas `repo`)
- Une classe par fichier, nommée comme le fichier

## Accesseurs et construction

- Pas de champ mutable public
- **Constructeur plutôt que setters** : un objet naît valide ou ne naît pas. Un objet créé vide
  puis rempli par une suite de setters traverse une période où son état est incohérent, et un
  setter oublié ne produit aucune erreur
- **Entités** : un constructeur `protected` sans argument pour Hibernate, un constructeur public
  prenant les champs obligatoires, des getters, et **aucun setter**. Une transition d'état passe
  par une méthode qui la nomme et porte sa règle (`markAsDone()`, pas `setStatus()`)
- **Services et controllers** : un seul constructeur, pour l'injection des dépendances, champs
  `private final`, **ni getter ni setter**. Une dépendance n'est pas une donnée à exposer, et un
  `getRepository()` sur un service permettrait à un controller de court-circuiter la couche métier
- **`equals` / `hashCode`** : générés d'office sur les records. **Non redéfinis sur les entités**
  tant qu'aucun besoin réel ne l'impose (entité placée dans un `Set`, relation `@OneToMany`
  en `Set`). Le jour où ce besoin arrive, il fait l'objet d'un ADR, pas d'une improvisation :
  une clé basée sur l'`id` change de valeur au moment de la persistance, une clé basée sur tous
  les champs touche les relations en lazy
- **Lombok n'est pas une dépendance du projet.** Java 21 couvre le besoin avec les records. Si
  Lombok est ajouté un jour, `@Data` et `@EqualsAndHashCode` restent interdits sur une entité
