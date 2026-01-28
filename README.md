# Arkanoid - Java Arcade Game

A classic Arkanoid (brick-breaker) game implementation in Java, developed as part of an Object-Oriented Programming course. This project demonstrates core OOP principles, design patterns, and game logic implementation.

![Game Screenshot](screenshot.png) 
## 🎮 Game Features
* **Classic Gameplay:** Paddle, ball, and destructible blocks.
* **Score System:** Tracking score throughout the game.
* **Collision Detection:** Custom physics logic for ball interactions with blocks and paddle.
* **Level Design:** Pre-defined block patterns and colors.
* **Smooth Animations:** 60 FPS loop using the `biuoop` GUI library.

## 🛠️ Tech Stack
* **Language:** Java (JDK 17+)
* **Build Tool:** Apache Ant
* **GUI Library:** biuoop (Bar-Ilan University OOP Library)
* **Concepts:** Inheritance, Polymorphism, Interfaces, Listeners, Game Loop.

## 🚀 How to Run

### Option 1: Quick Play (Recommended)
You don't need to compile the code! Just download the latest version and run it.
1.  Ensure you have [Java 17 or higher](https://www.java.com/en/download/) installed.
2.  Download the `arkanoid.jar` file from the **[Releases](../../releases)** section.
3.  Run the following command in your terminal (or double-click the file):
    ```bash
    java -jar arkanoid.jar
    ```

### Option 2: Build from Source
If you want to modify the code or build it yourself:
1.  Clone this repository.
2.  Ensure you have **Apache Ant** installed.
3.  Run the following commands:
    ```bash
    ant compile  # Compiles the source code
    ant run      # Runs the game
    ```
    To create a standalone JAR file:
    ```bash
    ant jar
    ```

## 👨‍💻 Author
**Tohar Yahakov Cohen**

---
*Developed at Bar-Ilan University, 2024.*