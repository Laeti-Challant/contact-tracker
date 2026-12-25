# CLAUDE.md

Constitution du projet. Chargée au début de chaque session.

Ce fichier ne contient que des **règles permanentes**. Les tâches en cours vivent dans
`docs/tasks.md`, jamais ici.

---

## Ce qu'est ce projet

API REST d'un CRM personnel et mono-utilisateur, pour gérer les contacts de LC Impulsion.

La version 1 enregistre les contacts et leur prochaine action datée, puis liste ces actions par
date, les retards en premier. Hors périmètre : le board (prévu en version 2), les notifications,
l'envoi de mails, les devis, les factures et le suivi de candidatures.

C'est aussi un projet d'apprentissage du développement piloté par spec : Laetitia conçoit, décide
de l'architecture et relit le code. Claude exécute des tâches bornées, définies dans `docs/tasks.md`.

## Stack

- Java 21, Spring Boot 4.2.1, PostgreSQL 18
- Gradle, toujours via le wrapper `./gradlew`
- Lancer les tests : `./gradlew test` (Docker doit être démarré, ADR 002)
- Spring Boot 4 a renommé des starters : `spring-boot-starter-webmvc` remplace
  `spring-boot-starter-web`, et chaque brique a son starter de test (`-webmvc-test`,
  `-data-jpa-test`). Ne pas reprendre un exemple écrit pour Boot 3 sans le vérifier

## Architecture

Architecture en couches, un package par couche sous `io.github.laetichallant.contacttracker` :

```
controller/   expose le HTTP, ne contient aucune règle métier
service/      porte les règles métier, seul endroit qui orchestre
repository/   accès aux données, interfaces Spring Data
domain/       entités JPA et objets métier
dto/          objets d'entrée et de sortie de l'API
```

Règles de dépendance, à respecter sans exception :

- `controller` appelle `service`, jamais `repository` directement
- `service` appelle `repository`
- Une entité JPA ne sort **jamais** d'un controller. Toujours passer par un DTO
- Aucune annotation Spring dans `domain/` (les annotations JPA sont permises)

Formes attendues : des records pour les DTO, des classes annotées JPA pour les entités.

Voir `docs/adr/001-architecture-en-couches.md`.

## Règle de tests

**Aucun code métier n'est écrit avant le test qui le décrit.**

Ordre imposé pour chaque tâche :

1. Écrire le test depuis le critère d'acceptation de la spec
2. Le lancer et vérifier qu'il échoue **pour la bonne raison**
3. Écrire le code minimal qui le fait passer
4. Refactorer si utile, puis relancer les tests : ils doivent rester verts
5. Relire, commiter

## Conventions de code

- Code, noms de classes, noms de variables et commentaires : **en anglais**
- Documentation fonctionnelle (`docs/`) et échanges : **en français**

## Git

Modèle : **GitHub Flow**. `main` + branches courtes + pull request. Voir
`docs/adr/003-github-flow.md`.

- `main` est toujours déployable, et toujours vert
- Branches : `feature/<sujet>`, `fix/<sujet>`, `chore/<sujet>`, `docs/<sujet>`. Jamais de commit
  direct sur `main`
- Toute branche revient dans `main` par une **pull request**, jamais par un merge local
- Messages de commit : **Conventional Commits, en anglais**
  (`feat:`, `fix:`, `test:`, `docs:`, `chore:`, `refactor:`, `ci:`)
- Un commit = une tâche terminée = des tests verts
- **Aucune mention de Claude ni de co-auteur IA dans les messages de commit**

### Découpage des pull requests

Une PR est une **tranche verticale** : un seul cas d'usage, traversant toutes les couches
concernées, avec ses tests.

## Où vivent les artefacts

- `docs/specs/NNN-titre.md` : une fonctionnalité, le quoi et le pourquoi. Aucun code
- `docs/adr/NNN-titre.md` : une décision d'architecture, avec les options écartées
- `docs/tasks.md` : les tâches, avec leur critère de « fini »
- `.claude/rules/java.md` : les conventions de code Java

## Ce que Claude ne doit pas faire

- Implémenter une fonctionnalité absente de `docs/specs/`. Si le besoin est réel, proposer d'abord
  une spec ou une modification de spec, et attendre la validation
- Traiter plusieurs tâches de `docs/tasks.md` dans un même passage
- Ajouter une dépendance sans le dire explicitement et sans justifier pourquoi
- Modifier `docs/adr/` : un ADR accepté est figé. Le faire évoluer signifie en écrire un nouveau
  qui remplace le précédent
- Écrire un secret, un mot de passe ou une chaîne de connexion en dur dans le dépôt
- Reformuler ou « améliorer » spontanément la spec en la recopiant dans le code

## Définition de « fini »

Une tâche est terminée quand, et seulement quand :

- [ ] Son critère d'acceptation est vérifié par un test automatisé
- [ ] `./gradlew test` est vert
- [ ] Laetitia peut expliquer chaque ligne ajoutée
- [ ] Le commit respecte la convention ci-dessus
