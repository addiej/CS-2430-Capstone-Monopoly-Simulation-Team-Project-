# CS-2430-Capstone-Monopoly-Simulation-Team-Project-4

# Monopulator – Monopoly Simulation

CS 2430 – Discrete Structures  
Fall 2026 – Programming Project 4
Dylan Parry
Addie Hurst
Anupa Dulal

## Project Description

Monopulator is a Java-based, single-player Monopoly movement simulator designed to calculate empirical landing probabilities across all 40 board spaces and compare two jail-exit strategies.

## Requirements

- Java 8 or newer
- Eclipse IDE or another Java-compatible development environment

## Build and Run Instructions

1. Import or create a Java project.
2. Create a package named `monopulator`.
3. Place all five Java source files inside the package.
4. Compile and run `Simulator.java` as a Java application.
5. Locate the generated `output` folder in the project directory.

## Source Files

- Card.java – Defines card effects.
- Deck.java – Manages Chance and Community Chest decks.
- Game.java – Implements movement, dice, card effects, and jail rules.
- Strategy.java – Defines the two jail-exit strategies.
- Simulator.java – Executes simulations and exports results.

## Simulation Output

The program performs 20 independent simulations totaling 20 million turns and generates 80 datasets at checkpoints of 1,000, 10,000, 100,000, and 1,000,000 turns.

Generated output includes:

- Individual simulation CSV files
- all_datasets.csv
- comparison.csv
- summary.txt

Fixed random seeds allow the simulation results to be reproduced.
