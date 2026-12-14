<div align="center">

# Furiah Visuals — Fabric / Ornithe Port
<img width="1600" height="900" alt="furiahvisuals" src="https://github.com/user-attachments/assets/7abf5b41-607c-4fd3-a713-2bf4a51b18bc" />

**high-end visuals for 1.8.9 • Fabric / Ornithe (OneClient)**

[![Stars](https://img.shields.io/github/stars/HitsConfigs-3/Furiah-Visuals-Fabric?style=for-the-badge&color=7891FF)](https://github.com/HitsConfigs-3/Furiah-Visuals-Fabric/stargazers)
[![Forks](https://img.shields.io/github/forks/HitsConfigs-3/Furiah-Visuals-Fabric?style=for-the-badge&color=7891FF)](https://github.com/HitsConfigs-3/Furiah-Visuals-Fabric/network/members)
[![Issues](https://img.shields.io/github/issues/HitsConfigs-3/Furiah-Visuals-Fabric?style=for-the-badge&color=7891FF)](https://github.com/HitsConfigs-3/Furiah-Visuals-Fabric/issues)

*make sure to drop a star ⭐️*
<img src="https://capsule-render.vercel.app/api?type=waving&height=120&section=header&fontSize=70&fontColor=FFFFFF&animation=fadeIn&theme=tokyonight" width="100%" />

</div>

## where this comes from

This repository is **not** the original mod. It is a **port**:

| | |
|---|---|
| **Original project** | [Furiah Visuals](https://github.com/4everdies/furiahvisuals) — made by **Furiah**, remapped/extended to **Forge 1.8.9** by **4everdies** |
| **Original source** | https://github.com/4everdies/furiahvisuals |
| **This port** | Fabric / Ornithe (OneClient) 1.8.9 |
| **Port by** | **Dream Visuals** |
| **Sponsored by** | **HitsConfigs** |
| **Repository** | https://github.com/HitsConfigs-3/Furiah-Visuals-Fabric |

All credit for the original concept, effects and assets goes to **Furiah** and **4everdies**.
This repo only carries the Fabric/Ornithe (OneClient) port of their work, done by
**Dream Visuals** and sponsored by **HitsConfigs**.

## what is this

Furiah Visuals is a pure visual mod for Minecraft **1.8.9**, built for **Fabric / Ornithe** and made to run on the **OneClient** launcher.  
It adds high-resolution effects without changing gameplay:

- Target auras
- Hit & kill effects
- Landing impacts
- Trails
- Reworked particles
- 3D weapons
- Item glow
- Ambience & dynamic skies
- Motion blur
- Dynamic-island HUD
- Restyled UI

Everything is client-side only. just visuals.

Works on Fabric/Ornithe 1.8.9 (OneClient).

## how to build

1. Clone the repo:
   ```bash
   git clone https://github.com/HitsConfigs-3/Furiah-Visuals-Fabric.git
   ```

2. Build it using the Gradle wrapper:
   ```bash
   ./gradlew build
   ```

3. Grab the generated `.jar` from `build/libs/furiahvisuals.jar` and drop it into your OneClient `mods` folder.

The build uses Fabric Loom + Ploceus with MCP `stable_22` mappings and Calamus generation 2,
so the source keeps the same Minecraft names used by 1.8.9 MCP while producing an
intermediary-remapped Fabric mod.

## features

- Fully remapped to Fabric/Ornithe 1.8.9 (Calamus gen 2)
- Runs on OneClient without Forge
- Dynamic HUD/weapon/trail/particle effects preserved
- Reflection hooks (profiler, renderer, particles, skins, HUD) translated from
  SRG to intermediary through the bundled `furiah_srg.txt` table

## credits

- **Furiah** — original Furiah Visuals
- **4everdies** — original Forge 1.8.9 remap ([4everdies/furiahvisuals](https://github.com/4everdies/furiahvisuals))
- **Dream Visuals** — Fabric / Ornithe (OneClient) port
- **HitsConfigs** — sponsor

## legal stuff

According to the official [Minecraft guidelines](https://help.minecraft.net/hc/en-us/articles/4409139065613-Mods-for-Minecraft-Java-Edition), players are allowed to modify the game with mods.  
This project is a client-side modification for the Java Edition.  
Use it at your own risk on public servers.

---

Port by **Dream Visuals** • sponsored by **HitsConfigs** • original mod by [Furiah](https://github.com/4everdies/furiahvisuals)
<img src="https://capsule-render.vercel.app/api?type=waving&height=100&section=footer&animation=fadeIn&theme=tokyonight" width="100%" />
