# Sudoku Game Using Arrays and Stack — Console Edition

This Java console project offers 4x4, 6x6 and 9x9 board choices.

## Sudoku rules used
- **4x4:** Each row and column must contain numbers from 1 to 4 without repetition. Each 2x2 box must also contain no repeated numbers.
- **6x6:** Each row and column must contain numbers from 1 to 6 without repetition. Each 2x3 box must also contain no repeated numbers.
- **9x9:** Standard Sudoku rules apply, including rows, columns and 3x3 boxes.

The original project document specifies Java Swing and a 9x9 board. This version is a console adaptation and adds the requested board-size selection. The 9x9 option retains the document's standard Sudoku rules and features.

## Features
- Board-size menu: 4x4, 6x6 or 9x9
- Four preset puzzles per board size, selected randomly
- Number input and validation
- Protection for original puzzle numbers
- Custom array-based Stack with PUSH, POP, PEEK and isEmpty
- Undo and Reset
- Elapsed game timer
- Automatic completion check and congratulations for a valid solution
- In-memory completed-game history implemented as a singly linked list
- Return to board-size menu

## Files
- `Main.java` — application entry point and board-size menu
- `SudokuBoard.java` — original/current 2D arrays and display
- `SudokuValidator.java` — move and solution validation
- `SudokuRules.java` — derives box dimensions from board size
- `Move.java` — stores move details
- `CustomStack.java` — custom array-based stack
- `GameHistory.java` — singly linked list of completed games
- `SudokuConsole.java` — console interaction

## Run in Eclipse
1. Extract the ZIP.
2. In Eclipse choose **File > Import > General > Projects from Folder or Archive**.
3. Select the extracted `SudokuGameConsole_Updated` folder and finish.
4. Open `src/Main.java`.
5. Right-click and choose **Run As > Java Application**.

## Run from terminal
```bash
javac -d out src/*.java
java -cp out Main
```


## Console grid display
The board is drawn with visible cell borders. The 4x4 board has separators
for 2x2 boxes, the 6x6 board for 2x3 boxes, and the 9x9 board for 3x3 boxes.
