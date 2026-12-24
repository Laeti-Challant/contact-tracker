# ADR 004 : Gradle plutôt que Maven

---

## Statut

**Accepté**

Date : 2026-12-24

## Contexte

Ce projet a été généré avec Maven en août. Je ne connais pas beaucoup Maven, j'ai toujours utilisé Gradle. L'application en était à son état initial, pas encore de code métier.

## Options envisagées

### Option A : garder Maven

- Pour :
  - Explorer Maven,
  - Apprendre une nouvelle compétence
- Contre :
  - Un outil moins moderne
  - Prendre du temps sur l'outil

### Option B : passer à Gradle

- Pour :
  - Outil déjà connu
  - Gain de temps
- Contre :
  - Moins utilisé en entreprise
  - Je vais utiliser une application avec Maven durant mon alternance.

## Décision

Le projet passe sous Gradle.

**Pourquoi celle-là :** pour se consacrer uniquement aux specs et à l'utilisation de l'IA.

**Pourquoi pas l'autre :** Maven me fait prendre du temps et m'empêche de me focaliser sur la mission de cette création d'application qu'est la rédaction de specs et d'ADR pour travailler avec l'IA.

## Conséquences

L'utilisation de Gradle me permet de me concentrer sur mon objectif premier. J'apprendrai Maven avec un autre projet. Ce qui me demandera du temps en plus.
La CI sera lancée grâce à `./gradlew test`
