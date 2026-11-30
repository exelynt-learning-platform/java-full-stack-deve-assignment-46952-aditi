# Java Tic-Tac-Toe (2D)

## Project Overview

This repository contains the completed assignment demonstrating Git remote setup, multi-branch pushing, cloning into a secondary directory, making remote updates, and pulling changes back into the original working directory, along with a lightweight, console-based **Tic-Tac-Toe** game written in Java using a `3×3` character grid (`char[][]`).

### `TicTacToe.java`
A console-based two-player Tic-Tac-Toe game built with object-oriented encapsulation, named constants (`BOARD_SIZE`, `MAX_MOVES`), input validation (handling out-of-range numbers, non-numeric inputs, taken slots, and `EOF` input stream termination), formatted `3×3` grid dividers, and a `'q'` quit option.

## Features

## Features

- **Zero External Dependencies:** Uses only standard Java (`java.util.Scanner`).
- **Input Validation:** Safely handles non-numeric input, out-of-range numbers (`< 1` or `> 9`), already-occupied slots, and `EOF` stream termination.
- **Grid Coordinate Mapping:** Maps slot numbers `1–9` directly to row (`(slot - 1) / 3`) and column (`(slot - 1) % 3`) coordinates.
- **Win & Draw Detection:** Checks all rows, columns, and diagonals after every move, declaring a draw after 9 moves if no player wins.
- **Quit Option:** Allows either player to exit cleanly mid-game by entering `'q'`.

- **Java Development Kit (JDK)** 8 or higher installed on your system.

## How to Run

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher installed on your system.

### Compile & Run
1. **Save the code** as `TicTacToe.java`.
2. **Compile the program** in your terminal:
   ```bash
   javac TicTacToe.java
   ```
3. **Run the game:**
   ```bash
   java TicTacToe
   ```

---

## How to Play

Players **`X`** and **`O`** take turns selecting an open slot from **`1` to `9`** (or **`q`** to quit):

```text
 1 | 2 | 3 
---+---+---
 4 | 5 | 6 
---+---+---
 7 | 8 | 9 
```

- The first player to align three matching symbols horizontally, vertically, or diagonally wins.
- If all 9 slots are filled with no winner, the game ends in a draw.

---

## Project Structure

```text
├── TicTacToe.java      # Main Tic-Tac-Toe source code
└── README-TTT.md       # Project documentation
```

---

## GitHub & Remote Repository Workflow

### 1. Repository & Branch Structure
- **Remote Repository (`origin`):** `https://github.com`
- **Main Assignment Branch:** `github-remote-repositories-week1-41`
- **Feature Branch 1:** `feature-1` — Initial `TicTacToe.java` game logic and board setup
- **Feature Branch 2:** `feature-2` — Input validation, `EOF` handling, quit option (`'q'`), and grid formatting

### 2. Connect Remote & Push Main + Both Feature Branches
```bash
# Verify remote repository connection
git remote -v

Players **`X`** and **`O`** take turns selecting an open slot from **`1` to `9`**:

```text
 1 | 2 | 3
---+---+---
 4 | 5 | 6
---+---+---
 7 | 8 | 9
```

- First player to align three matching symbols horizontally, vertically, or diagonally wins.
- If all 9 slots are filled with no winner, the game ends in a draw.

## Project Structure

```text
├── TicTacToe2D.java   # Main 2D Tic-Tac-Toe source code
└── README-TTT.md      # Project documentation
```

---

## Commit History Summary

- `feat: add TicTacToe game with input validation and win detection`
- `fix: handle EOF input stream, add quit option ('q'), and format board grid`
- `docs: add notes from cloned folder`
- `docs: document remote workflow, branches, and commit messages in README-TTT.md`
