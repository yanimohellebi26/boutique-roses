# Boutique de Fleurs — Génie Logiciel

[![CI](https://github.com/yanimohellebi26/boutique-roses/actions/workflows/ci.yml/badge.svg)](https://github.com/yanimohellebi26/boutique-roses/actions/workflows/ci.yml)

Application de bureau Java (Swing) pour une **boutique de fleurs en ligne**, réalisée en équipe dans le cadre d'un cours de Génie Logiciel. Elle met en œuvre les patrons **MVC**, **DAO** et **Observer**, avec une base **SQLite** et une suite de **168 tests JUnit 5**.

## Fonctionnalités

- Création de compte et connexion (client ou fleuriste), comptes stockés dans SQLite
- Accueil client : personnalisation de bouquet, panier, avis
- Personnalisation de bouquet : choix des fleurs, du papier et du vase, description mise à jour en direct
- Panier synchronisé entre les vues grâce au patron Observer
- Modèle métier : fleurs (`Rose`, `Tulipe`, `Orchidee`…), `Bouquet`, `Produit`, `Commande`, `Client`, `Fleuriste`
- Interface Swing conçue avec l'éditeur de formulaires de NetBeans (fichiers `.form`)

## Architecture

```mermaid
flowchart LR
    subgraph Vue["Vue — Swing (package Vues)"]
        V1[VueCreationDeCompte]
        V2[VueConnexion]
        V3[VueAccueilClient]
        V4[VuePersonnalisationBouquetClient]
        V5[VuePanierClient]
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
    O -.->|"miseAJour(panier)"| V4 & V5
    C --> P
    P --> B --> F
    V1 & V2 --> GU --> UD --> DB
    PD & CD --> DB
```

### Patron Observer : ajout d'un bouquet au panier

```mermaid
sequenceDiagram
    actor Client
    participant VP as VuePersonnalisationBouquetClient
    participant C as Controller (Observable)
    participant P as Panier
    participant VPa as VuePanierClient
    Client->>VP: clic « Validez et ajouter au panier »
    VP->>C: ajouter(bouquet)
    C->>P: ajouterBouquet(bouquet)
    C-->>VP: miseAJour(panier)
    C-->>VPa: miseAJour(panier)
    Note over VP,VPa: chaque vue abonnée réaffiche le contenu du panier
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
│   ├── Vues/                    # vues Swing (.java + .form NetBeans), interface Observer
│   ├── model/                   # fleurs, Bouquet, Panier, Produit, Commande, utilisateurs
│   ├── services/                # GestionUtilisateurs, GestionProduits, GestionCommandes
│   └── dao/                     # UtilisateurDAO, ProduitDAO, CommandeDAO (JDBC)
├── main/resources/images/       # icônes et photos de l'interface
└── test/java/                   # 15 classes de test JUnit 5 + Mockito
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
mvn verify        # compile, lance les 168 tests JUnit 5 et produit le rapport JaCoCo
```

- 15 classes de test (JUnit 5 + Mockito) : modèle, DAO (connexions JDBC simulées), services et une vue Swing.
- Rapport de couverture : `target/site/jacoco/index.html`.
- `testPersonnalisationBouquet` ouvre une fenêtre Swing : il faut un affichage. Sur une machine sans écran (CI, serveur), lancer `xvfb-run -a mvn verify`.

## Limites connues

Projet pédagogique, pas une application de production :

- les mots de passe sont stockés en clair dans SQLite ;
- `CommandeDAO` enregistre le panier sous forme de résumé JSON, mais ne reconstruit pas les bouquets à la relecture ;
- côté fleuriste, `VueDetailsBoutiqueFleuriste` et `VueAjoutBouquetBoutique` sont des maquettes sans action (la seconde n'est ouverte nulle part).

## Équipe

Projet réalisé à quatre (voir l'historique git) : Bahdjjaa, Alicia Abib, douniahalit et yanimohellebi26.

## Licence

[MIT](LICENSE).

Photos de l'interface (`marche-fleurs`, `boutique-fleuriste`, `bouquet-vase`, `bouquet-panier`, `rose`, `rosiers-en-pot`) : images générées par IA (Gemini 2.5 Flash Image), aucun lieu réel.

## Technologies

`Java 21` · `Swing` · `Maven` · `SQLite` · `JUnit 5` · `Mockito` · `JaCoCo` · `MVC` · `DAO` · `Observer`
