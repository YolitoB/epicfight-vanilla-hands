# Epic Fight Vanilla Hands

Client-side addon that keeps vanilla first-person hands and held items visible during ordinary actions in Epic Fight combat mode. It switches to Epic Fight's animated model during attacks, combo transitions, sustained guard, and supported spellcasting animations.

## Requirements

- Minecraft 1.21.1 with NeoForge and Java 21
- Epic Fight 21.18.0
- EFIS Compat 3.1.0 and Iron's Spells 'n Spellbooks for the optional spellcasting integration

## Installation

Place the release JAR in your client's `mods` folder. In Epic Fight's **Model** settings, enable **First-person Model**. Restart Minecraft after replacing an older version of the addon.

Version 1.2.0 recognizes EFIS Compat's spell preparation, release, and channeling animations. The addon uses the animation playing in Epic Fight to decide when to return to the vanilla hands.
