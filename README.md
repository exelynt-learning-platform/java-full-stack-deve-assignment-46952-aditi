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

1. **Compile the source and test files:**
   ```bash
   javac LeetTranslator.java LeetTranslatorTest.java
   ```

2. **Run the translator demo:**
   ```bash
   java LeetTranslator
   ```

3. **Run the unit tests:**
   ```bash
   java LeetTranslatorTest
   ```
   

