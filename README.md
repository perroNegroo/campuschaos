<div align="center">

# Campus Chaos

**A Java 17 command-line board game with multi-session management, dynamic command availability, and validated custom maps.**

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white)
![Build](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)
![Interface](https://img.shields.io/badge/interface-CLI-4B5563)
![Project](https://img.shields.io/badge/type-academic%20project-6B7280)

</div>

## Overview

Campus Chaos is a turn-based board game inspired by *Malefiz*. Players move figures from individual starting positions toward a shared target, capture opposing figures, relocate obstacles, and interact with special fields such as safety zones, villages, and forests.

The application runs entirely in the terminal and supports multiple independent game sessions at the same time. Each session stores its own board, players, turn state, optional random seed, and game progress.

## Highlights

- **Multi-session gameplay** — create, inspect, switch between, and delete independent games.
- **Custom text-based maps** — load boards directly from plain-text files.
- **Strict board validation** — invalid layouts are rejected before a session starts.
- **State-aware command system** — only commands valid in the current game state are shown by `help`.
- **Deterministic dice rolls** — optional seeds make game sessions reproducible.
- **Complete turn handling** — rolling, spawning, movement, captures, obstacle placement, skipping, and rematches.
- **Object-oriented field model** — pathways, obstacles, targets, starts, safety zones, villages, forests, and empty cells are represented by dedicated classes.
- **Java 17 compatibility** — implemented without external runtime dependencies.

## Game Rules at a Glance

- Every player owns **five figures**.
- Players act in alphabetical order.
- A figure may enter the board when its start field is free.
- A move must use the **exact** value of the current dice roll.
- Figures may jump over other figures, but not over obstacles.
- Landing on an opponent captures that figure; landing on your own figure is not allowed.
- Landing on an obstacle removes it and requires the player to place it elsewhere.
- Figures in safety zones cannot be captured.
- A figure captured inside the village is moved to the forest.
- The first player to land exactly on the target wins.

## Requirements

- **JDK 17 or newer**
- **Apache Maven 3.8+** for the recommended build workflow

No third-party Java libraries are required.

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd campuschaos-main
```

### 2. Compile with Maven

```bash
mvn clean compile
```

### 3. Run the application

```bash
java -cp target/classes campuschaos.Main
```

The program starts without command-line arguments and displays:

```text
Welcome to CampusChaos 2024. Enter 'help' for more details.
```

### Compile without Maven

On Unix-like systems, the project can also be compiled directly with `javac`:

```bash
mkdir -p out
javac --release 17 -d out $(find src -name "*.java")
java -cp out campuschaos.Main
```

## Map File Format

A board is stored as a plain-text grid. Every character represents one field. Spaces represent positions that are not part of the board. Shorter lines are padded internally with spaces to match the longest row.

### Field Symbols

| Symbol | Meaning |
|:---:|---|
| `T` | Target field |
| `P` | Standard pathway |
| `O` | Standard obstacle |
| `p` | Village pathway |
| `o` | Village obstacle |
| `Z` | Safety zone |
| `f` | Forest |
| `a`, `b`, `c`, ... | Player start fields |
| ` ` | Empty position outside the board |

Lowercase letters used for reserved field types are not available as player identifiers.

### Minimal Valid Example

Save the following content as `boards/simple-board.txt`:

```text
aPPPPPT
      P
bPPPPPP
```

Then start a two-player session:

```text
start session Demo boards/simple-board.txt 2
```

## Board Validation

Before a session is created, the application validates the supplied map. Among other checks, a board must satisfy the following conditions:

- contain exactly one target field;
- contain between 2 and 21 unique player start fields;
- provide enough playable fields for five figures per player;
- avoid completely filled `2 x 2` areas;
- avoid isolated or insufficiently connected fields;
- contain a connected village when village fields are present;
- contain exactly one forest when a village exists;
- contain neither a village nor a forest when the other is absent.

The map contents are printed before the session starts, including when validation fails.

## Command Reference

Commands are entered through standard input. Availability depends on the active session and the current turn state.

### General Commands

| Command | Description |
|---|---|
| `help` | Shows all commands currently available. |
| `quit` | Terminates the application. |

### Session Management

| Command | Description |
|---|---|
| `start session <id> <map-path> <players> [seed]` | Creates a new session and makes it active. |
| `show session [id]` | Shows one session or all sessions in creation order. |
| `switch session <id>` | Changes the active session. |
| `delete session <id>` | Deletes a session. Deleting the active session leaves no session active. |

Session IDs may contain letters and digits. The player count must be at least 2 and may not exceed the number of start fields on the selected map.

### Gameplay Commands

| Command | Description |
|---|---|
| `show` | Prints the current board state. |
| `current player` | Shows the active player and the current dice value, if already rolled. |
| `roll dice` | Rolls automatically in a seeded session. |
| `roll dice <1-6>` | Supplies the dice value in an unseeded session. |
| `new figure` | Places the next available figure on the current player's start field. |
| `move <figure-id> (<distance> <direction>)+` | Moves a figure using one or more direction segments. |
| `move obstacle (<distance> <direction>){1,2}` | Places a captured obstacle relative to its former position. |
| `skip turn` | Skips the turn only when no legal move exists. |
| `rematch` | Restarts a completed game with the same session settings. |

Valid directions are `up`, `down`, `left`, and `right`.

### Movement Examples

Move figure `A1` four spaces using two segments:

```text
move A1 3 right 1 down
```

Relocate an obstacle one field down and two fields right:

```text
move obstacle 1 down 2 right
```

The sum of all movement distances must equal the current dice value. A figure may not visit the same field more than once during a single move.

## Example Session

```text
Welcome to CampusChaos 2024. Enter 'help' for more details.
start session Demo boards/simple-board.txt 2 42
aPPPPPT
      P
bPPPPPP
Demo
It's player A's turn.
show session
Demo* -> Players: A,B | Map: boards/simple-board.txt | Seed: 42
roll dice
3
new figure
A1
current player
It's player A's turn. Dice Roll: 3
move A1 3 right
It's player B's turn.
quit
```

An asterisk after a session ID marks the active session.

## Board Display

During `show`, the original map symbols are preserved unless occupied by a figure:

- the current player's figures are displayed using their figure number;
- other players' figures are displayed using the owning player's uppercase letter;
- a forest containing one or more figures is displayed as `F`;
- an obstacle currently waiting to be relocated is temporarily omitted from the board.

## Architecture

The application separates command handling, session state, game logic, board modelling, movement rules, and map validation.

```text
src/campuschaos/
├── Main.java
├── command/
│   ├── CommandHandler.java
│   └── orders/
│       ├── session and gameplay commands
│       ├── move/
│       │   ├── movement commands
│       │   ├── movement execution helpers
│       │   └── validation utilities
│       └── skipturn/
├── model/
│   ├── game/
│   │   ├── Game.java
│   │   ├── player/
│   │   └── turn/
│   ├── gameboard/
│   │   ├── BoardLauncher.java
│   │   └── field/
│   ├── session/
│   └── txtmanager/
│       └── tests/
└── README.md
```

### Main Components

| Component | Responsibility |
|---|---|
| `Main` | Validates startup arguments and launches the command loop. |
| `CommandHandler` | Parses user input and dispatches commands. |
| `GameOrder` | Defines the common command contract for execution, argument validation, and availability. |
| `SessionManager` | Stores all sessions and tracks the active session. |
| `Session` | Holds configuration, players, seed, map path, and game state. |
| `Game` | Coordinates players, turns, board state, captures, and victory. |
| `Turn` | Tracks dice, movement, obstacle placement, and completion state. |
| `BoardLauncher` | Converts map symbols into typed field objects. |
| `GameBoardTestManager` | Runs the board-validation pipeline. |

## Error Handling

Invalid commands, unavailable actions, malformed arguments, invalid maps, and illegal moves produce an error message beginning with `Error,`. The application remains active and waits for the next command.

Examples include:

```text
Error, Unknown command: example
Error, Move command arguments are incorrect.
Error, given board doesn't follow the requirements for the program
```

## Design Notes

- Commands implement a shared interface, keeping execution and validation responsibilities consistent.
- Session state is isolated so several games can coexist in one process.
- Board fields use polymorphism to define display, accessibility, and movement behavior.
- Movement validation is split into path checking, direction validation, target calculation, and action execution.
- Breadth-first search is used to determine whether a legal move exists before allowing a turn to be skipped.
- Seeded sessions use `java.util.Random` for reproducible dice sequences.

## Academic Context

This project was developed for a Java programming assignment at Karlsruhe Institute of Technology. It demonstrates object-oriented modelling, command-line interface design, state management, file parsing, validation, and game-rule implementation.
