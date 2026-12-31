# XyverUtilities

A Minecraft Paper plugin built with Java, intended to provide a collection of utilities and tools for Minecraft server environments.

**XyverUtilities** is a personal development project focused on experimenting with and developing utility-based features for Minecraft servers.

The repository currently contains the plugin's source code. It is not distributed as a precompiled plugin.

## 📌 Project Status

**Status:** Early Development

XyverUtilities is currently a work in progress. Features, implementation, and overall functionality are subject to change.

## 🛠️ Built With

- **Java 21** – Primary programming language.
- **Paper API 1.21.4** – Minecraft server platform.
- **Gradle (Kotlin DSL)** – Build automation.

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 21.
- Git.
- A Minecraft server running Paper 1.21.4 or compatible.
- An IDE with Java and Gradle support (IntelliJ IDEA recommended).

### Cloning the Repository

```bash
git clone https://github.com/XyverNexus/XyverUtilities.git
cd XyverUtilities
```

### Compiling the Plugin

On Windows:

```bash
gradlew.bat build
```

On Linux/macOS:

```bash
./gradlew build
```

Once the build completes successfully, the compiled plugin `.jar` should be available in:

```text
build/libs/
```

### Installing the Plugin

1. Compile the project.
2. Locate the generated `.jar` file inside `build/libs/`.
3. Copy the `.jar` into your Minecraft server's `plugins/` directory.
4. Restart your Paper server.

**Note:** A successful build is required before the plugin can be installed. The repository itself is not a ready-to-use plugin download.
