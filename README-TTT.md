# Java Full-Stack Development Assignment — GitHub & Remote Repositories

This repository contains the completed assignment demonstrating Git remote setup, multi-branch pushing, cloning into a secondary directory, making remote updates, and pulling changes back into the original working directory.

---

## Project Overview

### `TicTacToe.java`
A console-based two-player Tic-Tac-Toe game built with object-oriented encapsulation, named constants (`BOARD_SIZE`, `MAX_MOVES`), input validation (handling out-of-range numbers, non-numeric inputs, taken slots, and `EOF` input stream termination), formatted 3x3 grid dividers, and a `'q'` quit option.

---

## Prerequisites & Running the Code

- **Java Development Kit (JDK):** Version 8 or higher

### Compile & Run
```bash
javac TicTacToe.java
java TicTacToe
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

# Push main assignment branch
git checkout github-remote-repositories-week1-41
git push -u origin github-remote-repositories-week1-41

# Push first feature branch
git checkout -b feature-1
git push -u origin feature-1

# Push second feature branch
git checkout github-remote-repositories-week1-41
git checkout -b feature-2
git push -u origin feature-2
```

### 3. Clone into a New Folder, Make a Change & Push
```bash
# Navigate outside the original repository folder and clone into a new directory
cd ..
git clone https://github.com assignment-clone-2
cd assignment-clone-2

# Switch to the assignment branch, make an edit, commit, and push
git checkout github-remote-repositories-week1-41
echo "Verified remote clone, edit, and push workflow." >> README.md
git add README.md
git commit -m "docs: update README from secondary cloned folder"
git push origin github-remote-repositories-week1-41
```

### 4. Pull the Change Back into Original Folder
```bash
# Return to the original project directory and pull the remote update
cd ../java-full-stack-deve-assignment-46952-aditi
git checkout github-remote-repositories-week1-41
git pull origin github-remote-repositories-week1-41
```

---

## Commit History Summary
- `feat: add TicTacToe game with input validation and win detection`
- `fix: handle EOF input stream, add quit option ('q'), and format board grid`
- `docs: update README from secondary cloned folder`
- `docs: document remote workflow, branches, and commit messages in README`
