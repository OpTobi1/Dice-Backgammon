# Dice & Backgammon

## Overview
This Java project simulates a standard 6-sided die and applies it to basic board game mechanics, specifically focusing on Backgammon movement rules.

## Features
* **6-Sided Die Simulation (`Die`):** * Generates random roll values between 1 and 6.
  * Allows setting a specific face value, automatically re-rolling if the provided value is outside the 1-6 range.
* **Standard Rolling Test (`RollingDie`):** A basic implementation to roll two dice, print their individual values, and calculate their sum.
* **Backgammon Movement Logic (`Backgammon`):** * Rolls two dice.
  * If the values are different, it instructs the player to advance by each value separately.
  * If the player rolls a "Double" (both dice show the same value), it instructs the player to advance 4 times that value.

## File Structure
* `Die.java`: The core class representing a single 6-sided die.
* `RollingDie.java`: A basic test class demonstrating dice rolling and summing.
* `Backgammon.java`: A class that implements Backgammon movement rules based on dice rolls.

## How to Run
1. Open your terminal or command prompt.
2. Compile the files: `javac Die.java RollingDie.java Backgammon.java`
3. To test standard rolling, run: `java RollingDie`
4. To run the Backgammon simulator, run: `java Backgammon`
