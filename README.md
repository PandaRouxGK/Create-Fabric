# Create — Fabric 26.4.1

Create ajoute des mécanismes, des machines, des trains et des montages kinétiques à
Minecraft.

## Le portage

Ce dépôt est un fork de Killian (PandaRouxGK). La branche de travail est `port/26.4`.
Elle porte Create 6.0.10 de Minecraft 26.3 vers Minecraft 26.4.1 sur Fabric. Rien n'est
fusionné dans la branche par défaut (`mc26.3/dev`).

## L'amont

- Mod d'origine : Create, par simibubi. La licence reste dans `LICENSE`, avec les
  notices de `licenses/` (Flywheel, Ponder, NightConfig, Create-Fly).
- Modèle de dépôt : `nedogimov-m/Create-Fabric`, le port Fabric de Create.
- Repris : les sources communes et client, les datagen, les ressources et les game tests.
  Flywheel et Ponder restent les dépendances d'origine.

## Versions du parc

Minecraft 26.4.1, Fabric Loader 0.20.1, Loom 1.19.7, Fabric API 0.170.0+26.4.1, Sodium
mc26.4-0.9.4-fabric, Java 25, backend Vulkan, GPU Intel Arc A750. Version du mod :
6.0.10-port.1+mc26.4.1.

## Build

```sh
./gradlew build
```

Sortie : `build/libs/create-fabric-6.0.10-port.1+mc26.4.1.jar`. Les tests unitaires
sortent dans `build/test-results/test/`, et les game tests dans `build/run/gameTest/`.

## Le jar

- Fichier : `build/libs/create-fabric-6.0.10-port.1+mc26.4.1.jar`
- Copie de test : `jars-26.4/create-fabric-6.0.10-port.1+mc26.4.1.jar`
- Taille : 19 087 826 octets
- SHA-256 : `559d4ab1c522ec03db8a10f8bef90e3eebe85de13fb78744571c488c251b3f42`

Reconstruit le 24/12/2026 avec les onglets créatifs thématiques (branche `feat/creative-tabs`).

## Changements du port

- `dfbc5fde` — cible Minecraft 26.4, Fabric loader et Loom.
- `4b2661a0` — adapte les sources communes à l'API Minecraft 26.4.
- `cab7f7c3` — adapte le rendu client et les écrans à 26.4.
- `f9f40f67` — corrige les tags de fluide des catalyseurs de fan et les sons de blocs.
- `a3728a10` — porte les game tests sur 26.4.
- `8846f085` — aligne les onglets créatifs sur Create 6.0.10.
- `a05fb9ec` — journalise les items que l'onglet créatif traite comme 3D.
- `35ace734` — porte Create 6.0.10 sur Minecraft 26.4.1 (Fabric API 0.170.0+26.4.1,
  version 6.0.10-port.1+mc26.4.1).
- `e65a0d02` — corrige la rotation à la clé sur la presse mécanique.
- Onglets créatifs : dix onglets thématiques (`create:automation`, `equipment`, `food`, `kinetics`,
  `logistics`, `materials`, `palettes`, `power`, `redstone`, `trains`) à la place de `base` + `palettes`.

## Tests fonctionnels 26.4.1

- Game tests : **3243 requis, 3243 passés**.
- Tests unitaires : **60 tests, 0 échec, 0 erreur, 0 ignoré** (6 classes :
  KineticGraph, ControlledKineticGraph, SequencedKineticGraph, ContinuousOBBCollider,
  SimpleRegistry, IngredientAllocation).
- Onglets créatifs : `create:base` a 294 items et `create:palettes` en a 295, identiques à
  la référence. Vérifié par le client gametest 26.4.1, pas par la session MCP.
- Machine : `creative_motor` → cogwheel → shaft → mechanical press transforme un lingot
  de fer en plaque.
- Familles logistique, fluides, kinétique, redstone et train : les blocs posés sont
  valides.
- Clé sur un shaft et sur la presse : OK après correction.
- Goggles et overlay : OK.
- Aucune exception dans le journal.

Incertain : la gantry carriage n'est pas testée en déplacement complet. La pompe est
validée en rotation, sans transfert vers un tank. Pas de trajet de train. Le redstone
link n'est pas appairé.

## Ce qui reste ouvert

- Gantry carriage : déplacement complet non testé.
- Pompe : rotation validée, transfert vers un tank non testé.
- Train : aucun trajet complet.
- Redstone link : pas d'appairage testé.
- Aucun tag Git n'existe sur cette branche ; le port n'est pas publié.

## Rappel

Rien n'est fusionné dans la branche par défaut. Ce fork vit sur `port/26.4`.

La licence et les notices d'origine restent dans `LICENSE` et `licenses/`.
