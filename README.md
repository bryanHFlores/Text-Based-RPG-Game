# Text-Based RPG Game

A console-based role-playing game built with Java. This project was created to practice object-oriented programming, develop problem-solving skills, and explore how different programming concepts can work together in a larger application.

Players can battle different enemies, earn experience and coins, improve their characters, purchase upgrades, and face a level-scaled boss.

## Features

- **Turn-Based Combat:** Battle enemies using attacks, healing, critical hits, and dodge mechanics.
- **Enemy Variety:** Fight Goblins, Orcs, Dragons, and the final boss, Evil Santa.
- **Elite Enemies:** Encounter stronger versions of regular enemies with improved stats and rewards.
- **Dynamic Boss Scaling:** Evil Santa's stats and experience rewards scale based on the player's level.
- **Character Progression:** Earn experience, level up, and improve health, attack, and defense.
- **Inventory System:** Manage items using Java collections.
- **Equipment System:** Use armor to increase character defense.
- **Skill Shop:** Spend in-game currency to purchase character upgrades.
- **Randomized Gameplay:** Enemy stats, critical hits, and dodge chances introduce variation into battles.

## Object-Oriented Programming

This project uses several object-oriented programming concepts:

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and getter methods |
| Inheritance | Player and Enemy inherit from Character |
| Abstraction | Enemy is an abstract class |
| Polymorphism | Enemy subclasses override shared methods |
| Constructor Overloading | Regular and elite enemy constructors |
| Composition | Player manages an inventory collection |

### Class Structure

```text
Character
├── Player
└── Enemy (Abstract)
    ├── Goblin
    ├── Orc
    ├── Dragon
    └── EvilSanta
```

Additional classes include:

- `Battle` – Handles combat encounters and battle logic.
- `Armor` – Represents equipment that increases defense.
- `RPGGame` – Main entry point and game menu.

## Technologies Used

- Java
- Java Collections Framework
  - HashMap
  - LinkedHashMap
  - Map
- Object-Oriented Programming
- Java Random Class
- Scanner for console input

## Getting Started

### Requirements

- Java Development Kit (JDK)
- Java IDE or code editor (such as Visual Studio Code or IntelliJ IDEA)

### Running the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/bryanHFlores/Text-Based-RPG-Game.git
   ```

2. Open the project in your preferred Java IDE.

3. Compile the Java source files.

4. Run the `RPGGame` class to start the game.

## Project Goals

This project was developed by me back in High School as a way to strengthen my Java programming fundamentals and apply concepts beyond isolated exercises.

Rather than focusing on individual programming problems, I wanted to build a project that connects multiple classes and systems into one application. It gave me experience working with inheritance, object interactions, collections, game logic, and debugging.

## Potential Errors & Project Status

This project was originally developed as a solo project when I was still relatively new to Java. Since I was learning as I built it, there may be bugs, inefficient implementations, or areas that could be improved.

I welcome feedback and suggestions. If you encounter any errors or issues while exploring the code, please feel free to let me know.

I also plan to revisit this project to fix existing bugs, improve code organization, and make the overall architecture more scalable and maintainable.

## Future Goals

Before anything I plan to organize the files and add packages to all classes

One of my long-term goals is to expand this project beyond a console-based RPG and eventually turn it into a 2D game using [LibGDX](https://libgdx.com/).

Before reaching that stage, I plan to revisit the existing codebase, improve its architecture, and make the game systems more modular so they can be reused in a graphical environment.

Planned improvements include:

- Fix existing bugs and improve input validation.
- Refactor repeated code and improve scalability.
- Organize classes using Java packages.
- Expand the inventory, equipment, and skill systems.
- Implement a save/load system for player progress.
- Develop a 2D graphical interface using LibGDX.
- Introduce visual character movement, animations, and combat.
- Expand the world with additional enemies, locations, and quests.

The goal is to use the current project as a foundation for a larger RPG while continuing to improve my Java programming and game development skills.

## Author

Personal Java programming project developed for learning and practicing object-oriented programming.
