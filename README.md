# 2D Crossy Road (Python + Pygame)

Originally Developed: Fall 2022
Refactored: Spring 2026

Team: Sam Cox, Elenaor Brooks & Jonas Fleenor


A simple Joust-style arcade game built with **Java** and **Swing**, organized around game components and event-driven updates. The game includes multiple enemy types (ground, flying, tracking, elite, boss), egg drops and collection, score/lives tracking, level progression via level files, music changes for boss level, and a game-over restart flow.

---

## Features

- **Component-based game architecture**
  - `MainApp.java` wires together `GameComponent`, keyboard handlers, and a timer-based game loop.
- **Keyboard-driven gameplay**
  - Arrow-key movement controls for the hero in a side-view arena.
- **Enemy variety + behaviors**
  - Ground/flying patrol enemies, tracking and elite tracking enemies, and a multi-life boss enemy.
- **Egg mechanics**
  - Defeated enemies drop eggs; collecting eggs increases score, and uncollected eggs can hatch into stronger enemies.
- **Scoring, lives, and level trackingg**
  - HUD-style scoreboard tracks score, lives, and current level.
- **Level progression + restart**
  - Progress through four levels, with reset/restart controls and game-over handling.
- **Audio**
  - Standard level music and separate boss music on the final level.

---

## Requirements
- Java (JDK 8+)
- A Java IDE or command-line javac/java

## Run Instructions
```
cd src
javac mainApp/*.java
java mainApp.MainApp
```

## Controls
- **Keyboard**
  - Left Arrow: move left
  - Up Arrow: flap/jump
  - Right Arrow: move right
- **Debugging/Manual level advance**
  - U: next level
  - D: previous level
  - R: reset game to Level 1