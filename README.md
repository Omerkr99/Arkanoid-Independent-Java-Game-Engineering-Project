# My Game

A retro brick-breaker written in Java and JavaFX: six levels, special blocks, falling power-ups and a final boss fight.

![Gameplay](docs/screenshot.png)

## Features

- Campaign of six levels, loaded from a text file, plus a level select screen
- Block types: normal, unbreakable (several hits), bonus, slow, exploding and death
- Power-ups: laser paddle, fireball, multi-ball, fast ball, shield, extra life, wider and narrower paddle
- Boss level with a moving target, beam attacks and its own power-up drops
- Particle effects, screen shake, sound effects with four volume levels
- Local leaderboard

## Controls

| Key | Action |
| --- | --- |
| Left / Right | Move the paddle |
| Up / Down, Enter | Navigate menus |
| P | Pause (Space resumes) |
| Space | Continue on screens; change the volume during play |
| R / Q | Restart / quit after a game over |

On the name entry screen, type capital letters (Caps Lock or Shift) and use the Left arrow to delete.

## Running from source

Requires Windows and JDK 21 or newer. The JavaFX libraries are included in `libs/javafx`.

- **IntelliJ IDEA:** open the project folder and run `Main`.
- **Standalone app:** run `build-exe.bat`. It creates `dist/MyGame/MyGame.exe` and a shareable `dist/MyGame.zip`. Players do not need Java installed.

## Project structure

| Path | Contents |
| --- | --- |
| `src/Engine` | JavaFX window, drawing, keyboard input and image loading |
| `src/Game` | Game loop, collisions and geometry |
| `src/Blocks`, `src/Entities`, `src/Boss`, `src/PowerUps` | Game objects |
| `src/Effects`, `src/Sounds`, `src/Fonts` | Visual effects, audio and the pixel font |
| `src/Levels`, `src/Screens`, `src/Ui` | Level loading, screens and the HUD |
| `resources` | Images, sounds and level definitions |
