# Solitaire Card Game — Java

A Java console application containing two card games: **Higher or Lower** and **Blackjack**. The program includes multilingual support in **English, Spanish, and Hindi**, uses ANSI terminal colours for a more engaging console experience, and tracks game statistics and credits during play.

## Features

- Two playable card games:
  - Higher or Lower
  - Blackjack
- Three language options:
  - English
  - Español
  - हिंदी
- Console-based interactive menu
- Random card generation
- Card suits and ranks
- Blackjack card-value logic
- Credits system
- Win/loss tracking
- Games played statistics
- Coloured terminal output using ANSI escape codes
- Input handling through Java `Scanner`

## Tech Stack

- Java
- Java Standard Library
- Console / Terminal interface

## Project Structure

```text
Solitare-Card-Game-Java/
├── src/
│   ├── griffith/
│   │   ├── SolitaireCardGame1.java
│   │   └── package-info.java
│   └── module-info.java
├── bin/
├── .settings/
├── .classpath
├── .project
└── Solitaire Game Guidebook.docx
```

## Games Included

### Higher or Lower

The player is shown cards and predicts whether the next card will be higher or lower. The game keeps track of:

- Games played
- Games won
- Games lost
- Player credits

### Blackjack

The Blackjack mode uses standard card values, including face cards and Aces, and tracks:

- Games played
- Games won
- Games lost
- Player credits

## Multilingual Support

At launch, the program lets the player choose between:

1. English
2. Español
3. हिंदी

Menus and game messages are then displayed in the selected language.

## How to Run

### Requirements

Install a Java Development Kit (JDK), preferably Java 11 or newer.

Check that Java is installed:

```bash
java -version
javac -version
```

### Option 1 — Run from an IDE

You can open the project in an IDE such as:

- Eclipse
- IntelliJ IDEA
- Visual Studio Code with Java extensions

Then run:

```text
src/griffith/SolitaireCardGame1.java
```

### Option 2 — Run from the Terminal

Clone the repository:

```bash
git clone https://github.com/paakhiagrw-design/Solitare-Card-Game-Java.git
cd Solitare-Card-Game-Java
```

Compile the source file:

```bash
javac -d out src/griffith/SolitaireCardGame1.java
```

Run the program:

```bash
java -cp out griffith.SolitaireCardGame1
```

## Main Java Concepts Demonstrated

This project demonstrates the use of:

- Variables and constants
- Arrays
- Methods
- Conditional statements
- Loops
- User input
- Random number generation
- String handling
- Game-state tracking
- Console formatting
- Basic modular Java project structure

## Project Documentation

The repository also includes:

```text
Solitaire Game Guidebook.docx
```

This file contains additional documentation for the project.

## Notes

The repository name uses the spelling `Solitare-Card-Game-Java`, while the program itself is a card-game collection rather than a traditional Klondike Solitaire implementation.

ANSI colours may display differently depending on the terminal or IDE console being used.

## Author

**Paakhi**  
GitHub: [@paakhiagrw-design](https://github.com/paakhiagrw-design)

## License

This project is intended for educational and portfolio purposes. Add a license file if you want to define explicit reuse or distribution terms.
