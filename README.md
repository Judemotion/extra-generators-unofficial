<p align="center"><img src="src/main/resources/assets/extragenerators/icon.png" width="128" height="128" alt="Extra Generators - Unofficial Port"></p>
<h1 align="center">Extra Generators - Unofficial Fix</h1>
<p align="center">Fixes and improvements for Extra Generators on Fabric 1.20.1.</p>

> Unofficial. Not made, reviewed or supported by the original author. Please report problems [here](../../issues), not to them.

Original mod: [Extra Generators](https://www.curseforge.com/minecraft/mc-mods/extra-generators) by **lucaargolo (D4rkness_King)**, [source code](https://github.com/lucaargolo/extra-generators).

## Changes

- **JEI and EMI:** new page for the thermoelectric generator, showing the cold block, the generator, the hot block and the energy per tick.
- **Wrench:** sneak + right-click a generator with any `#c:tools/wrench` or `#c:wrenches` item to pick it up with its items, fluid, fuel and energy.
- **Mining:** generators are as hard as deepslate and can be mined with any pickaxe.
- **Energy kept:** breaking a generator keeps its stored energy, shown in the tooltip.
- **Server fix:** the tank packet is only accepted from a player who has that generator open and in range.
- **Energy values:** fixed swapped digits for dragon's breath, the wither rose and the dragon head.
- **Recipe book:** the recipes of the 18 generators are now unlocked.
- French translation of the new texts.

See [CHANGELOG.md](CHANGELOG.md) for the details.

## How this repository works

The source code of the 1.20.1 version is not in the original repository, which stops at 1.19. This repository therefore holds **only the changes**, and a script that applies them to the original jar.

| Folder | Content |
| --- | --- |
| `src/main/java` | New classes |
| `src/main/resources` | New and changed data, texts and icon |
| `tools/patcher` | Changes to the existing classes, made with ASM |
| `tools/stubs` | Minimal declarations of Minecraft, JEI and EMI, only used to compile |

## Build

You need JDK 17 or newer, Python 3, `curl`, `zip` and `unzip`, and the original `extra-generators-1.2.1-BETA_1.20.1.jar`.

```sh
./build.sh path/to/extra-generators-1.2.1-BETA_1.20.1.jar
```

The patched mod is written to `build/libs`.

## Install

Replace the original jar with the patched one, on both the client and the server. Requires Fabric API and Fabric Language Kotlin.

## License

[Mozilla Public License 2.0](LICENSE), like the original mod. The changes were written with the help of an AI (Claude).
