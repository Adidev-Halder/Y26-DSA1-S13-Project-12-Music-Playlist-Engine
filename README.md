# TuneLoop — Music Playlist Engine (DSA-1)

**Course:** DSA-1 (26SC1203E) | **Domain:** Media & Entertainment

## Overview
TuneLoop models core music streaming operations in Java 11 using foundational data structures and algorithms:
- **Module 1 (`M1_MostPlayedSong.java`):** Finds the most played song, play count, and distinct song count in $O(n)$ time using both a direct Count-Array and a `HashMap`.
- **Module 2 (`M2_PartyElimination.java`):** Simulates a circular elimination round (Josephus problem) recursively in $O(n)$ time to find the surviving song.

## Project Structure
- `src/` — Java source files (`Main.java`, `M1_MostPlayedSong.java`, `M2_PartyElimination.java`)
- `bin/` — Compiled Java `.class` files
- `doc/` — Project abstract (`abstract.md`)

## How to Compile & Run
From the project root directory:
```bash
javac -d bin src/*.java
java -cp bin Main
```
