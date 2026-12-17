# Sudoku Game - Viva Guide

## 30-second introduction

> This is a Java console Sudoku game supporting 4x4 and 9x9 boards. It demonstrates a two-dimensional array for storing the board, a custom array-based stack for undo, and a singly linked list for completed-game history. The game randomly selects from preset puzzles, validates moves against Sudoku rules, tracks elapsed time, and records the completion time when a player solves a puzzle.

## How the program runs

1. **The main menu appears.** The player can choose a 4x4 board, a 9x9 board, view completed games, or exit. This flow is in `src/Main.java`.
2. **A puzzle is selected.** The board class randomly chooses one of four preset puzzles for the selected size. This is random selection, not Sudoku puzzle generation.
3. **The game is initialized.** A board, validator, undo stack, and console game are created. The game history is created once in the main program and shared between rounds.
4. **The player interacts with the board.** The console displays the grid, elapsed time, and options to enter a number, undo, reset, or return to the main menu. See `src/SudokuConsole.java`.
5. **Moves are checked before being applied.** The game checks the position, protects original clues, checks the number range, then checks for duplicates in the row, column, and box. See `src/SudokuValidator.java` and `src/SudokuRules.java`.
6. **A valid solve ends the round.** When the board is full, the validator checks the complete solution. If valid, the game congratulates the player, shows the completion time, adds a history record, and returns to the main menu.

## Data structures used

### 1. Two-dimensional array: Sudoku board

In `src/SudokuBoard.java`, the current puzzle is stored as an `int[][]`:

- Each outer-array element represents a row.
- Each value inside a row represents a cell.
- `0` represents an empty cell.
- Other values represent preset or player-entered numbers.

The board also keeps the original puzzle separately. This lets the game identify cells that the player cannot change and restore the same puzzle when Reset is selected.

**Why use an array?** Sudoku is naturally a row-and-column grid. An array makes it straightforward to get or update a cell using its row and column.

- Getting or setting one cell: **O(1)**
- Storing an `n x n` board: **O(n^2)**
- Checking whether the board is full: **O(n^2)**

### 2. Custom array-based stack: undo

`src/CustomStack.java` stores `Move` objects. Every accepted move records its row, column, previous value, and new value in `src/Move.java`.

The stack follows **LIFO**: *last in, first out*.

For example:

1. Enter a number in cell A.
2. Change a number in cell B.
3. Choose Undo.

The move in cell B is undone first because it was the most recent move. The stack pops that move and the game restores the cell's previous value.

- `push`: save a move.
- `pop`: remove the latest move for undo.
- `peek`: inspect the latest move without removing it.
- `isEmpty`: check whether there is anything to undo.
- `clear`: remove saved moves, used when resetting the puzzle.

Push and pop are **O(1)**. The stack is backed by an array with a capacity of 1000. The game checks whether a push succeeds before applying the move.

**Why a stack?** Undo naturally reverses the most recent action first, which is exactly the stack's LIFO behavior.

### 3. Singly linked list: completed-game history

`src/GameHistory.java` uses nodes. Each node stores a completed game's board size and completion time, plus a link to the next node.

The list has a `head` and a `tail`:

- A new result is attached after the tail.
- The tail is moved to the new node.
- Viewing history starts at the head and follows each node's `next` link.

Because a tail pointer is maintained, adding a result is **O(1)**. Displaying all results requires traversing the list, so it is **O(k)** for `k` completed games.

The history is kept **in memory for the current run only**; it is not saved to a file.

**Why a linked list?** It provides a clear example of storing records as connected nodes and traversing them. A queue is not used because the game has no natural “wait your turn” processing.

## Validation and timer

The validator checks a move by scanning the relevant row, column, and box. For the supported 4x4 and 9x9 boards, this takes **O(n)** time per move, where `n` is the board width.

The complete-board check examines each cell and validates it, which is **O(n^3)** using the current approach.

The timer uses `System.nanoTime()` to measure elapsed time. It starts when a puzzle begins and is displayed when the board is shown. Resetting the puzzle does not restart the timer.

## Common viva questions

### Why does an empty cell contain `0`?

The valid Sudoku values start at 1, so `0` can clearly represent an empty cell.

### Why keep both the original board and current board?

The original board preserves the clues and gives Reset a known state to restore. The current board changes as the player makes moves.

### How does the game protect preset clues?

It checks whether the chosen cell is non-zero in the original puzzle before accepting a change.

### How does undo know what to restore?

Each `Move` stores the cell coordinates and the value that was there before the move. Undo pops the latest move and writes that previous value back.

### What happens when the user resets?

The current board is restored from the original puzzle and the undo stack is cleared. The timer continues.

### Does the program generate Sudoku puzzles?

No. It randomly selects one of four preset puzzles for the chosen board size.

### What are the project's limitations?

It has no puzzle generator, persistent history, queue, hashing, tree, or graph feature. It is intentionally a small console project focused on arrays, stacks, and linked lists.

## Class responsibilities

| Class | Responsibility |
| --- | --- |
| `Main` | Main menu, board-size selection, and shared game history |
| `SudokuBoard` | Preset selection, current/original grids, reset, and display |
| `SudokuValidator` | Move validation and complete-board validation |
| `SudokuRules` | Derives box dimensions for supported board sizes |
| `SudokuConsole` | Reads player actions and runs the game loop |
| `CustomStack` | Stores moves for undo |
| `Move` | Stores the details needed to undo one move |
| `GameHistory` | Singly linked list of completed games |
