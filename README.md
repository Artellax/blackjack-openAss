# Blackjack (JavaFX)

A Blackjack game against the dealer, made for the PRC1 Q2 open assignment. (for the retake....)

## How to play
- Click **Start**. You and the dealer get two cards each, and one dealer card stays hidden.
- **Hit** takes another card, **Stand** ends your turn. The dealer then draws until it has 17 or more.
- The closest to 21 without going over wins. Over 21 is a bust, and an equal total is a tie.

## How to run
1. Open the project in IntelliJ and wait until Maven has loaded it. The first time, Maven downloads
   JavaFX and JUnit automatically.
2. Open `Launcher.java` (in `blackjack.ui`) and click the green arrow next to `main`.
   (Or run `javafx:run` from the Maven panel.)


## Structure
- `blackjack.model`: the game logic (`cards`, `players`, `game`, `exceptions`), without JavaFX
- `blackjack.ui`: the JavaFX screens
