# Java Tic-Tac-Toe (2D)

A lightweight, console-based **2D Tic-Tac-Toe** game written in Java using a `3×3` character grid (`char[][]`).

## Features

- **Zero External Dependencies:** Uses only standard Java (`java.util.Scanner`).
- **Input Validation:** Safely handles non-numeric input, out-of-range numbers (`< 1` or `> 9`), and already-occupied slots.
- **2D Grid Logic:** Maps slot numbers `1–9` directly to row (`slot / 3`) and column (`slot % 3`) coordinates.
- **Win & Draw Detection:** Checks all rows, columns, and diagonals after every move, declaring a draw after 9 moves if no player wins.

## Prerequisites

- **Java Development Kit (JDK)** 8 or higher installed on your system.

## How to Run

1. **Save the code** as `TicTacToe2D.java`.
2. **Compile the program** in your terminal:
   ```bash
   javac TicTacToe2D.java
   ```
3. **Run the game:**
   ```bash
   java TicTacToe2D
   ```

## How to Play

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
