
<div align="center">

<img src="src/flower.png" width="100" alt="Tic-Tac-Toe Logo">

# Tic-Tac-Toe AI

*Classic gameplay meets intelligent decision-making.*

![Java](https://img.shields.io/badge/Java-F4B8C5?style=for-the-badge&logo=openjdk&logoColor=55434A)
![Java Swing](https://img.shields.io/badge/Java_Swing-F5EBD2?style=for-the-badge&logoColor=55434A)
![Minimax](https://img.shields.io/badge/Minimax-FFE8A0?style=for-the-badge)
![Alpha-Beta](https://img.shields.io/badge/Alpha--Beta_Pruning-B9DDB5?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-1.0-E9C4D5?style=for-the-badge)

A Java-based Tic-Tac-Toe desktop application featuring an intelligent opponent, three AI difficulty levels, and a custom pastel-themed graphical interface.

</div>

---

## Features

- Human vs. Human and Human vs. AI game modes.
- Three AI difficulty levels.
- Live scoreboard tracking wins and draws.
- Random starting player selection.
- Automatic winner and draw detection.
- Winning combination highlighting.
- Replay functionality with score preservation.
- Main menu and difficulty selection screens.
- Custom graphical user interface.

---

## AI Difficulty Levels

| Difficulty | Strategy |
|------------|----------|
| ![Easy](https://img.shields.io/badge/Easy-B9DDB5?style=flat-square) | Random selection of available cells. |
| ![Medium](https://img.shields.io/badge/Medium-FFE8A0?style=flat-square) | Prioritizes winning moves and blocks immediate opponent threats. |
| ![Hard](https://img.shields.io/badge/Hard-F4B8C5?style=flat-square) | Uses Minimax with Alpha-Beta Pruning to determine optimal moves. |

### Minimax with Alpha-Beta Pruning

The Hard difficulty uses Minimax to recursively explore possible game states and determine the optimal move.

Alpha-Beta Pruning improves search efficiency by eliminating branches that cannot influence the final decision, reducing unnecessary computations while preserving optimal decision-making.

---

## Application Screenshots

<div align="center">

<table>
  <tr>
    <td align="center">
      <b>Main Menu</b><br>
      <img src="Screenshots/HomeScreen.png" width="350" alt="Main Menu">
    </td>
    <td align="center">
      <b>Difficulty Selection</b><br>
      <img src="Screenshots/difficultyMenu.png" width="350" alt="Difficulty Selection">
    </td>
  </tr>
  <tr>
    <td align="center">
      <b>Human vs. Human</b><br>
      <img src="Screenshots/humanVsHuman.png" width="350" alt="Human vs. Human">
    </td>
    <td align="center">
      <b>Human vs. AI</b><br>
      <img src="Screenshots/humanVsAi.png" width="350" alt="Human vs. AI">
    </td>
  </tr>
</table>

</div>

---

## Technologies Used

![Java](https://img.shields.io/badge/Java-F4B8C5?style=flat-square&logo=openjdk&logoColor=55434A)
![Swing](https://img.shields.io/badge/Java_Swing-FFE8A0?style=flat-square)
![Eclipse](https://img.shields.io/badge/Eclipse_IDE-E9C4D5?style=flat-square&logo=eclipseide&logoColor=55434A)
![AI](https://img.shields.io/badge/Artificial_Intelligence-B9DDB5?style=flat-square)
![OOP](https://img.shields.io/badge/Object_Oriented_Programming-F5EBD2?style=flat-square)

---

## Project Structure

| File | Description |
|------|-------------|
| `Main.java` | Application entry point. |
| `Menu.java` | Main game mode selection screen. |
| `DifficultyMenu.java` | AI difficulty selection screen. |
| `TicTacToe.java` | Human vs. Human game mode. |
| `AIvsHuman.java` | Human vs. AI game mode. |
| `AI.java` | AI strategies and search algorithms. |
| `Logic.java` | Winning combination detection. |
| `flower.png` | Custom application icon. |

---


## Download & Play

[![Download Game](https://img.shields.io/badge/Download_Game-v1.0.0-F4B8C5?style=for-the-badge)](../../releases/latest)

1. Download `TicTacToe-AI.jar` from the latest release.
2. Ensure you have a compatible Java runtime installed.
3. Open a terminal in the download folder and run:

```bash
java -jar TicTacToe-AI.jar
```
No IDE or source code compilation is required.
---

## Project Purpose

This personal project was developed to explore the practical application of artificial intelligence, adversarial search, algorithm optimization, and object-oriented programming through an interactive desktop game.

---

<div align="center">

<img src="src/flower.png" width="35" alt="Flower">

*An independent personal project combining AI and interactive design.*

</div>
