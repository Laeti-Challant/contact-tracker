# Spec 001 : enregistrer un contact

## Objectif

Enregistrer une personne rencontrée ou repérée, avec un moyen de la joindre et l'origine du contact,
pour retrouver tous mes contacts au même endroit et ne plus en oublier.

## Informations d'un contact

| Obligatoire                                                 | Facultatif          |
| ----------------------------------------------------------- | ------------------- |
| Nom                                                         | Prénom              |
| Au moins un moyen de le joindre : mail, téléphone, LinkedIn | Fonction            |
| Catégorie de la source                                      | Entreprise          |
| Date d'obtention du contact                                 | Détail de la source |

## Règles

1. Si une information obligatoire manque, le contact n'est pas enregistré et l'erreur indique
   laquelle.
2. Un contact peut avoir plusieurs moyens d'être joint, un seul suffit.
3. La catégorie de la source est à choisir parmi : personne, salon, LinkedIn, recherche, autre.
4. Le détail de la source devient obligatoire quand la catégorie est « autre ».
5. Si la date d'obtention n'est pas renseignée, elle prend la date du jour.
6. Une date d'obtention postérieure à la date du jour est refusée, et l'erreur l'indique.

## Critères d'acceptation

### CA1 : enregistrer un contact avec le minimum (règles 1 et 2)

- Étant donné un contact « Martin », avec un téléphone, de catégorie « salon », obtenu le 05/11/2026
- Quand je l'enregistre
- Alors le contact est enregistré avec ces informations

### CA2 : refuser un contact sans moyen de le joindre (règles 1 et 2)

- Étant donné un contact « Jean », sans moyen de le joindre, de catégorie « personne », obtenu le
  06/11/2026
- Quand je l'enregistre
- Alors l'enregistrement est refusé, l'erreur indique qu'il faut au moins un moyen de le joindre, et
  aucun contact n'est ajouté

### CA3 : refuser la catégorie « autre » sans détail (règle 4)

- Étant donné un contact « Jacques », avec une adresse LinkedIn, de catégorie « autre », sans détail
  de la source, obtenu le 07/11/2026
- Quand je l'enregistre
- Alors l'enregistrement est refusé, l'erreur indique qu'il faut le détail de la source, et aucun
  contact n'est ajouté

### CA4 : refuser un contact sans nom (règle 1)

- Étant donné un contact sans nom, avec un téléphone, de catégorie « personne », obtenu le 08/11/2026
- Quand je l'enregistre
- Alors l'enregistrement est refusé, l'erreur indique qu'il faut un nom, et aucun contact n'est
  ajouté

### CA5 : utiliser la date du jour par défaut (règle 5)

- Étant donné que nous sommes le 25/12/2026, et un contact « Pierre », avec un mail, de catégorie
  « personne », sans date d'obtention
- Quand je l'enregistre
- Alors le contact est enregistré avec la date d'obtention du 25/12/2026

### CA6 : refuser une date d'obtention dans le futur (règle 6)

- Étant donné que nous sommes le 25/12/2026, et un contact « Louis », avec un téléphone, de catégorie
  « personne », obtenu le 26/12/2026
- Quand je l'enregistre
- Alors l'enregistrement est refusé, l'erreur indique que la date d'obtention ne peut pas être dans
  le futur, et aucun contact n'est ajouté

### CA7 : enregistrer un contact complet, avec plusieurs moyens de le joindre (règle 2)

- Étant donné un contact « Yves Petit », responsable qualité dans l'entreprise « Exemple SA », avec un
  téléphone et un mail, de catégorie « personne », avec le détail « recommandé par un collègue »,
  obtenu le 10/11/2026
- Quand je l'enregistre
- Alors le contact est enregistré avec toutes ces informations, dont les deux moyens de le joindre

### CA8 : refuser une catégorie qui n'existe pas (règle 3)

- Étant donné un contact « Sam », avec un mail, de catégorie « voisin », obtenu le 12/11/2026
- Quand je l'enregistre
- Alors l'enregistrement est refusé, l'erreur indique que la catégorie « voisin » n'existe pas, et
  aucun contact n'est ajouté

## Hors périmètre

- Enregistrer une date de contact ou de relance (spec 002)
- Modifier un contact
- Supprimer un contact
- Créer ses propres catégories de source
- Repérer les doublons : deux contacts identiques sont acceptés
