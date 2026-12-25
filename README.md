# Boutique de Fleurs — Génie Logiciel

[![CI](https://github.com/yanimohellebi26/boutique-roses/actions/workflows/ci.yml/badge.svg)](https://github.com/yanimohellebi26/boutique-roses/actions/workflows/ci.yml)

> **In English.** A Java Swing desktop application for a flower shop, built as a team for a software engineering course. It shows the MVC, DAO and Observer patterns on a SQLite database, for example when a customer composes a bouquet and the cart updates itself. 183 JUnit 5 tests run with Maven. This is coursework, not a production shop: passwords are stored in plain text and the order button is not connected to a service. There is no online demo.

Application de bureau Java (Swing) pour une **boutique de fleurs en ligne**, réalisée en équipe dans le cadre d'un cours de Génie Logiciel. Elle met en œuvre les patrons **MVC**, **DAO** et **Observer**, avec une base **SQLite** et une suite de **183 tests JUnit 5**.

![Écran de composition : à gauche le choix de la fleur, du papier et du vase, à droite le bouquet dessiné avec une étiquette par espèce](docs/captures/personnalisation-bouquet.png)

Le bouquet est dessiné en Java2D, une forme et une couleur par espèce. Il se complète à chaque tige ajoutée : le composant `DessinBouquet` est abonné au contrôleur par le patron Observer.

## Fonctionnalités

- Création de compte et connexion (client ou fleuriste), comptes stockés dans SQLite
- Accueil client : les dix fleurs vendues, avec leur prix, et l'accès au bouquet, au panier et aux avis
- Composition d'un bouquet : dix fleurs, trois papiers, deux vases ; le dessin et le prix suivent chaque choix
- Panier : chaque bouquet y est redessiné avec son prix, et les vues restent synchronisées grâce au patron Observer
- Modèle métier : fleurs (`Rose`, `Tulipe`, `Orchidee`…), `Bouquet`, `Produit`, `Commande`, `Client`, `Fleuriste`
- Interface Swing : composants déclarés dans l'éditeur de formulaires de NetBeans (fichiers `.form`), habillés et disposés par une classe commune, `Theme`

| Accueil | Panier |
|---|---|
| ![Accueil : les dix fleurs présentées comme une planche d'herbier](docs/captures/accueil-client.png) | ![Panier : trois bouquets posés sur une étagère avec leur prix](docs/captures/panier.png) |

## Architecture

```mermaid
flowchart LR
    subgraph Vue["Vue — Swing (package Vues)"]
        V1[VueCreationDeCompte]
        V2[VueConnexion]
        V3[VueAccueilClient]
        V4[VuePersonnalisationBouquetClient]
        V5[VuePanierClient]
        V6[DessinBouquet]
    end
    subgraph Ctrl["Contrôleur (package Controller)"]
        C[Controller]
        O[Observable]
    end
    subgraph Modele["Modèle (package model)"]
        P[Panier]
        B[Bouquet]
        F[FleurAbstraite<br/>Rose, Tulipe, …]
        U[Utilisateur<br/>Client, Fleuriste]
    end
    subgraph Services["Services"]
        GU[GestionUtilisateurs]
        GP[GestionProduits]
        GC[GestionCommandes]
    end
    subgraph DAO["DAO (JDBC)"]
        UD[UtilisateurDAO]
        PD[ProduitDAO]
        CD[CommandeDAO]
    end
    DB[(SQLite<br/>utilisateurs.db)]

    V4 & V5 -->|"ajouter / enlever"| C
    C -->|hérite de| O
    O -.->|"miseAJour(panier)"| V3 & V4 & V5
    O -.->|"bouquetModifie(bouquet)"| V4 & V6
    C --> P
    P --> B --> F
    V1 & V2 --> GU --> UD --> DB
    PD & CD --> DB
```

### Patron Observer : composer un bouquet et le mettre au panier

```mermaid
sequenceDiagram
    actor Client
    participant VP as VuePersonnalisationBouquetClient
    participant C as Controller (Observable)
    participant P as Panier
    participant D as DessinBouquet
    participant VA as VueAccueilClient
    Client->>VP: clic « Ajouter la tige »
    VP->>C: ajouterFleur(fleur)
    C-->>D: bouquetModifie(bouquet)
    C-->>VP: bouquetModifie(bouquet)
    Note over D: la nouvelle tige pousse dans le dessin
    Client->>VP: clic « Mettre au panier »
    VP->>C: validerBouquet()
    C->>P: ajouterBouquet(bouquet)
    C-->>VP: miseAJour(panier)
    C-->>VA: miseAJour(panier)
```

### Navigation entre les vues

```mermaid
flowchart LR
    A["VueCreationDeCompte<br/>(point d'entrée)"] -->|client| H[VueAccueilClient]
    A -->|fleuriste| F[VueDetailsBoutiqueFleuriste]
    A <--> L[VueConnexion]
    L -->|connexion réussie| H
    H --> PB[VuePersonnalisationBouquetClient]
    H --> PA[VuePanierClient]
    H --> AV[VueAvisClient]
    H -->|déconnexion| L
```

## Structure

```
src/
├── main/java/
│   ├── EBoutiqueDeFleurs.java   # point d'entrée (ouvre VueCreationDeCompte)
│   ├── Controller/              # Controller, Observable
│   ├── Vues/                    # vues Swing (.java + .form NetBeans), interface Observer,
│   │                            # Theme, Herbier (fleurs), DessinBouquet, PlancheHerbier
│   ├── model/                   # fleurs, Bouquet, Panier, Produit, Commande, utilisateurs
│   ├── services/                # GestionUtilisateurs, GestionProduits, GestionCommandes
│   └── dao/                     # UtilisateurDAO, ProduitDAO, CommandeDAO (JDBC)
├── main/resources/              # police National Park, photo de l'écran fleuriste
└── test/java/                   # 17 classes de test JUnit 5 + Mockito, outil CaptureVues
```

## Compilation et exécution

Prérequis : JDK 21 et Maven 3.8 ou plus récent.

```bash
mvn compile
mvn exec:java -Dexec.mainClass="EBoutiqueDeFleurs"
```

La base `utilisateurs.db` est créée dans le dossier courant au premier lancement (elle n'est pas versionnée). Le projet s'ouvre aussi directement dans NetBeans ou IntelliJ IDEA.

## Tests

```bash
mvn verify        # compile, lance les 183 tests JUnit 5 et produit le rapport JaCoCo
```

- 17 classes de test (JUnit 5 + Mockito) : modèle, DAO (connexions JDBC simulées), services et vues Swing. `TestDessinBouquet` compare les pixels du dessin avant et après chaque choix, et vérifie qu'aucun titre, libellé ou bouton des fenêtres client n'est tronqué.
- `TestCreationDeCompte` remplit l'écran d'inscription sur une base SQLite temporaire : un e-mail déjà pris ou une base inaccessible doit laisser l'écran ouvert, avec un message.
- Rapport de couverture : `target/site/jacoco/index.html`.
- `TestCreationDeCompte`, `testPersonnalisationBouquet` et `TestDessinBouquet` créent des fenêtres Swing : il faut un affichage. Sur une machine sans écran (CI, serveur), lancer `xvfb-run -a mvn verify`.

Les captures de ce README se refont avec :

```bash
mvn -q test-compile exec:java -Dexec.mainClass=CaptureVues -Dexec.classpathScope=test -Dexec.args=docs/captures
```

## Limites connues

Projet pédagogique, pas une application de production :

- les mots de passe sont stockés en clair dans SQLite ;
- `CommandeDAO` enregistre le panier sous forme de résumé JSON, mais ne reconstruit pas les bouquets à la relecture ;
- « Commander » et « Envoyer l'avis » ne sont pas reliés aux services : l'écran le dit au clic, rien n'est enregistré ;
- côté fleuriste, `VueDetailsBoutiqueFleuriste` et `VueAjoutBouquetBoutique` sont des maquettes sans action (la seconde n'est ouverte nulle part).

## Équipe

Projet réalisé à quatre (voir l'historique git) : Bahdjjaa, Alicia Abib, douniahalit et yanimohellebi26.

## Licence

[MIT](LICENSE).

Police [National Park](https://github.com/benhoepner/National-Park), licence [OFL 1.1](src/main/resources/fonts/NationalPark-OFL.txt). La photo de l'écran fleuriste (`boutique-fleuriste`) est générée par IA (Gemini 2.5 Flash Image) et ne montre aucun lieu réel.

## Technologies

`Java 21` · `Swing` · `Maven` · `SQLite` · `JUnit 5` · `Mockito` · `JaCoCo` · `MVC` · `DAO` · `Observer`
