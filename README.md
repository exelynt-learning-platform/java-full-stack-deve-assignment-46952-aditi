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

## Git Workflow

- **Profile README:** Published on personal GitHub profile repository.
- **Merged PRs:** [PR #1](../../pull/1), [PR #2](../../pull/2), [PR #3](../../pull/3)
- **Release:** [`v1.0.0`](../../releases/tag/v1.0.0)
