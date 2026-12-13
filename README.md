# Create — Fabric 26.4

Create ajoute des mécanismes, des machines, des trains et des montages kinétiques à
Minecraft.

## Le portage

Ce dépôt est un fork de Killian (PandaRouxGK). La branche de travail est `port/26.4`.
Elle porte Create 6.0.10 de Minecraft 26.3 vers Minecraft 26.4 sur Fabric. Rien n'est
fusionné dans la branche par défaut (`mc26.3/dev`).

## L'amont

- Mod d'origine : Create, par simibubi. La licence reste dans `LICENSE`, avec les
  notices de `licenses/` (Flywheel, Ponder, NightConfig, Create-Fly).
- Modèle de dépôt : `nedogimov-m/Create-Fabric`, le port Fabric de Create.
- Repris : les sources communes et client, les datagen, les ressources et les game tests.
  Flywheel et Ponder restent les dépendances d'origine.

## Versions du parc

Minecraft 26.4, Fabric Loader 0.20.1, Loom 1.19.7, Fabric API 0.169.3+26.4, Sodium
mc26.4-0.9.4-fabric, Java 25, backend Vulkan, GPU Intel Arc A750.

## Build

```sh
./gradlew build
```

Sortie : `build/libs/create-fabric-6.0.10-port.1+mc26.4.jar`. Les tests unitaires sortent
dans `build/test-results/test/`, et les game tests dans `build/run/gameTest/`.

## Le jar

- Fichier : `build/libs/create-fabric-6.0.10-port.1+mc26.4.jar`
- Taille : 19 084 064 octets
- SHA-256 : `6a875c6e6205dd1c7c3c739ac04feea4ef06ede6b96c8287bd63715a1975c85d`

Le jar est déjà construit. Il n'a pas été reconstruit pour ce README.

## Changements du port

- `dfbc5fde` — cible Minecraft 26.4, Fabric loader et Loom.
- `4b2661a0` — adapte les sources communes à l'API Minecraft 26.4.
- `cab7f7c3` — adapte le rendu client et les écrans à 26.4.
- `f9f40f67` — corrige les tags de fluide des catalyseurs de fan et les sons de blocs.
- `a3728a10` — porte les game tests sur 26.4.
- `8846f085` — aligne les onglets créatifs sur Create 6.0.10.
- `a05fb9ec` — journalise les items que l'onglet créatif traite comme 3D.

## Tests en jeu

- Game tests : **3243 tests requis, 3243 passés**, en 5,905 min. Journal :
  `build/run/gameTest/logs/latest.log`, ligne
  `All 3243 required tests passed :)`.
- Tests unitaires : **60 tests, 0 échec, 0 erreur, 0 ignoré** (6 classes :
  KineticGraph, ControlledKineticGraph, SequencedKineticGraph, ContinuousOBBCollider,
  SimpleRegistry, IngredientAllocation).
- Un run client (`build/run/clientGameTest/`) existe pour les onglets créatifs et la
  recherche dans l'inventaire créatif. Ses résultats ne sont pas résumés par un chiffre
  dans le dépôt.

Non vérifié ici : une session de jeu manuelle complète (Ponder, trains, chaînes de
montage) sur 26.4.

## Ce qui reste ouvert

- L'ordre des onglets créatifs ne suit pas exactement Create 6.0.10 en 26.4. La limite est
  décrite dans `26.4Fabric/captures/create-tabs/NOTE.md`.
- Aucun tag Git n'existe sur cette branche ; le port n'est pas publié.

## Rappel

Rien n'est fusionné dans la branche par défaut. Ce fork vit sur `port/26.4`.

La licence et les notices d'origine restent dans `LICENSE` et `licenses/`.
