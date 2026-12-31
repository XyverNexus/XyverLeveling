# XyverLeveling

A customizable leveling and progression framework for Minecraft Paper servers.

**XyverLeveling** is a Minecraft plugin designed to give server owners complete control over their own leveling systems, skills, progression paths, and level-based benefits.

Rather than providing predefined skills or forced progression mechanics, XyverLeveling aims to provide a flexible framework where server owners decide how everything works.

> **Project status:** Early Development. This repository currently contains the plugin's source code, not a precompiled plugin download.

## ✨ Core Concept

XyverLeveling allows server owners to create their own progression systems.

Possible examples include:

- **Lumberjack** – Progression related to chopping trees and breaking wood.
- **Mining** – Progression related to mining blocks and ores.
- **Farming** – Progression related to harvesting crops.
- **Fishing** – Progression related to fishing activities.
- **Combat** – Progression related to combat activities.

These are examples of potential server-created skills, not predefined skills included with the plugin.

## ⚙️ Customization & Configuration

The central philosophy of XyverLeveling is that server owners should have control over every aspect of their progression systems.

The intended customization includes:

- **Custom Skills** – Create and configure entirely custom leveling systems.
- **Progression Requirements** – Define how players earn experience and level up.
- **Level-Based Bonuses** – Configure the effects and benefits associated with individual levels.
- **Enable / Disable Bonuses** – Individually enable or disable specific boosts and effects.
- **Bonus Configuration** – Adjust bonus values, multipliers, and other effect parameters.
- **Activity Conditions** – Choose which actions, blocks, materials, or conditions contribute to progression.
- **Starting Levels** – Define the starting level for each skill.
- **Independent Skill Configuration** – Configure each skill without affecting other skills.

The goal is to ensure that server owners are never forced to use a particular skill, bonus, or progression mechanic.

## 📖 Example: Lumberjack

A server owner could create a skill called `Lumberjack`.

An example configuration might look like this:

| Level | Effect |
|---|---|
| 1 | No additional bonuses |
| 2 | x0.25 wood-breaking speed bonus |
| 3 | Custom configurable bonus |
| 4+ | Additional server-defined effects |

The server owner could independently configure:

- Which wood materials are affected.
- Whether leaves are excluded.
- Whether the breaking speed bonus is enabled.
- The bonus multiplier.
- Which activities award experience.
- The experience required for each level.

**This is an illustrative example of the intended functionality, not a currently implemented feature.**

## 🛠️ Built With

- **Java 21** – Primary programming language.
- **Paper API 1.21.4** – Minecraft server platform.
- **Gradle (Kotlin DSL)** – Build automation.

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 21.
- Git.
- A Minecraft server running Paper 1.21.4 or compatible.
- An IDE with Java and Gradle support.

### Cloning the Repository

```bash
git clone https://github.com/XyverNexus/XyverUtilities.git
cd XyverUtilities
```

### Building

**Windows:**

```bash
gradlew.bat build
```

**Linux/macOS:**

```bash
./gradlew build
```

After a successful build, the compiled plugin `.jar` should be available inside:

```text
build/libs/
```

### Installing

1. Build the project.
2. Locate the generated `.jar` file.
3. Place it inside your server's `plugins/` directory.
4. Restart your Paper server.

**Note:** This repository contains source code. It is not currently distributed as a ready-to-install plugin.

## 🗺️ Roadmap

- [ ] Establish the core leveling framework.
- [ ] Implement custom skill creation.
- [ ] Implement configurable progression requirements.
- [ ] Implement level-based effects and bonuses.
- [ ] Add individual bonus enable/disable controls.
- [ ] Add configurable activity and material conditions.
- [ ] Implement persistent player progression.
- [ ] Add configuration documentation.
- [ ] Add commands and administrative controls.
- [ ] Add testing and validation.

This roadmap is subject to change as development progresses.

## 📜 License

This project is distributed under the **Apache NON-AI License, Version 2.0**.

See [LICENSE.md](LICENSE.md) for the complete license terms.

## 👤 Author

**XyverNexus**

- GitHub: [@XyverNexus](https://github.com/XyverNexus)

---

<sub>Made by XyverNexus.</sub>
