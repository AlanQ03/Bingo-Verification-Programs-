# Bingo Verification Programs

## Overview

This project implements a Bingo verification program in both Java and Python. The programs determine whether a 5×5 Bingo card satisfies a specified winning pattern based on a sequence of called numbers.

The project explores how the same problem can be solved in two programming languages while applying algorithm design, two-dimensional data structures, matrix manipulation, input validation, and software testing.

## Features

- Verifies standard (straight) Bingo patterns in their original orientation.
- Supports custom (crazy) Bingo patterns in four orientations: 0°, 90°, 180°, and 270°.
- Checks whether all required spaces are marked and the most recently called number belongs to the winning pattern.
- Automatically marks the free space on the Bingo card.
- Validates pattern values, card dimensions, number formats, column ranges, and the number of free spaces.
- Processes multiple test cases through standard input.

## How It Works

Each test case consists of a 5×5 winning pattern, a sequence of called numbers, and a 5×5 Bingo card.

The winning pattern uses the following values:

| Value | Meaning |
| --- | --- |
| `0` | Space not required for the winning pattern |
| `1` | Required space in a straight pattern |
| `4` | Required space in a rotatable (crazy) pattern |

The program validates the input, constructs a marked card from the called numbers, and compares it with the required pattern. For crazy patterns, the program rotates the pattern in 90-degree increments to check all four orientations.

Possible outputs are:

| Output | Meaning |
| --- | --- |
| `VALID BINGO` | The pattern is satisfied and includes the most recently called number. |
| `NO BINGO` | No qualifying winning pattern is found. |
| `INPUT ERROR` | The input fails one or more validation checks. |

## Repository Structure

```text
java/
  BingoCheck.java
  test1.txt
python/
  BingoCheck.py
  BingoCheck_Final_20_Cases.txt
  BingoCheck_Expected_Outputs.txt
  actual_output.txt
```

## Running the Programs

No third-party dependencies are required. Run the following commands from the repository root with a Java Development Kit (JDK) or Python 3 installed, respectively.

### Java

```bash
cd java
javac BingoCheck.java
java BingoCheck < test1.txt
```

### Python

```bash
cd python
python3 BingoCheck.py < BingoCheck_Final_20_Cases.txt
```

For Windows PowerShell, use `Get-Content test1.txt | java BingoCheck` after compiling Java, or `Get-Content BingoCheck_Final_20_Cases.txt | python BingoCheck.py` for Python, from the respective directory.

## Testing

The repository includes sample inputs for Java and a 20-case test suite for Python. The Python tests cover valid Bingo patterns, incomplete patterns, rotated patterns, last-called-number checks, and invalid inputs. The recorded Python output matches the expected results for all 20 cases.

## Technical Concepts

- Java and Python programming
- Algorithm design and problem-solving
- Two-dimensional arrays and nested lists
- Matrix rotation and pattern matching
- Input parsing and exception handling
- Test case design and edge-case analysis

## Author

Alan Quintero — Computer Science student at Villanova University.
