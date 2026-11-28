# java-full-stack-deve-assignment-46952-aditi
Module &amp; Week Assignments - This repository contains module-wise and week-wise assignment submissions.

# LeetTranslator

A lightweight Java utility that converts standard English text into basic **Leet Speak (1337)** by substituting specific letters with visually similar numbers.

## Features

- **Case-Insensitive Translation:** Converts both uppercase and lowercase characters seamlessly while preserving the original casing of unmapped letters.
- **Null & Empty Safe:** Safely handles `null` and empty strings by returning an empty string (`""`) instead of throwing a `NullPointerException`.
- **Lightweight:** Uses Java's built-in `StringBuilder` with zero external dependencies.

## Character Mapping

| Original | Leet |
| :---: | :---: |
| `A` / `a` | `4` |
| `E` / `e` | `3` |
| `I` / `i` | `1` |
| `O` / `o` | `0` |
| `S` / `s` | `5` |
| `T` / `t` | `7` |

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
  
### Running the Code

1. **Save the file** as `LeetTranslator.java`.

2. **Compile** the program:
   ```bash
   javac LeetTranslator.java
   ```

3. **Run** the compiled class:
   ```bash
   java LeetTranslator
   ```

## Collaboration & PR Workflow

1. **Feature Branch:** Created a dedicated feature branch from `main` for development.
2. **Pull Request:** Opened a PR with a clear summary of changes and edge-case verification.
3. **Self-Review & Follow-up:** Added an inline review comment on `Files changed` and pushed a follow-up commit to complete the `README.md`.
4. **Merge & Cleanup:** Merged the PR into `main` and deleted the feature branch.

## Git Workflow & Assignment Deliverables

- **Repository Profile README:** Created and published on my GitHub profile repository.
- **Pull Requests Merged:**
  1. PR #1 (`feature/leet-translator`): Implemented the initial `LeetTranslator` class and core conversion logic.
  2. PR #2 (`fix/edge-cases`): Added `null`/empty input guards and verified punctuation handling.
  3. PR #3 (`docs/update-readme`): Added header output, documented edge cases, and finalized `README.md`.
- **Tag & Release:** Tagged commit on `main` and published release `v1.0.0`.
