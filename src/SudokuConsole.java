import java.util.Scanner;

public class SudokuConsole {
    private final Scanner scanner;
    private final SudokuBoard board;
    private final SudokuValidator validator;
    private final CustomStack moveStack;
    private final GameHistory gameHistory;
    private long startTimeNanos;

    public SudokuConsole(Scanner scanner, SudokuBoard board,
                         SudokuValidator validator, CustomStack moveStack,
                         GameHistory gameHistory) {
        this.scanner = scanner;
        this.board = board;
        this.validator = validator;
        this.moveStack = moveStack;
        this.gameHistory = gameHistory;
    }

    public void start() {
        startTimeNanos = System.nanoTime();
        boolean playing = true;

        while (playing) {
            board.display();
            System.out.println("\n" + board.getSize() + " x " + board.getSize() + " SUDOKU");
            System.out.println("Elapsed time: " + getElapsedTime());
            System.out.println("1. Enter or change a number");
            System.out.println("2. Undo last move");
            System.out.println("3. Reset puzzle");
            System.out.println("4. Back to board-size menu");
            System.out.print("Choose an option: ");

            int choice = readInteger();

            switch (choice) {
                case 1:
                    if (enterNumber()) {
                        playing = false;
                    }
                    break;
                case 2:
                    undoMove();
                    break;
                case 3:
                    board.reset();
                    moveStack.clear();
                    System.out.println("Puzzle reset to its original state.");
                    break;
                case 4:
                    playing = false;
                    break;
                default:
                    System.out.println("Please choose an option from 1 to 4.");
            }
        }
    }

    private boolean enterNumber() {
        int size = board.getSize();

        System.out.print("Enter row (1-" + size + "): ");
        int row = readInteger() - 1;
        System.out.print("Enter column (1-" + size + "): ");
        int column = readInteger() - 1;

        if (row < 0 || row >= size || column < 0 || column >= size) {
            System.out.println("Invalid position.");
            return false;
        }

        if (board.isOriginalCell(row, column)) {
            System.out.println("This original puzzle cell cannot be changed.");
            return false;
        }

        System.out.print("Enter number (1-" + size + "): ");
        int number = readInteger();

        if (number < 1 || number > size) {
            System.out.println("Enter a number from 1 to " + size + ".");
            return false;
        }

        if (!validator.isValidMove(board.getBoard(), row, column, number)) {
            System.out.println("Invalid move: duplicate number in the row, column or "
                    + SudokuRules.getBoxRows(size) + "x"
                    + SudokuRules.getBoxColumns(size) + " box.");
            return false;
        }

        int previousValue = board.getValue(row, column);
        Move move = new Move(row, column, previousValue, number);

        if (!moveStack.push(move)) {
            System.out.println("Undo history is full. Move was not entered.");
            return false;
        }

        board.setValue(row, column, number);
        if (board.isFull()) {
            if (validator.isCompleteAndValid(board.getBoard())) {
                System.out.println("Congratulations! You solved the Sudoku puzzle!");
                System.out.println("Completion time: " + getElapsedTime());
                gameHistory.addGame(size, getElapsedTimeSeconds());
                return true;
            }
        } else {
            System.out.println("Number entered successfully.");
        }
        return false;
    }

    private void undoMove() {
        if (moveStack.isEmpty()) {
            System.out.println("There are no moves to undo.");
            return;
        }

        Move latestMove = moveStack.pop();
        board.setValue(latestMove.getRow(), latestMove.getColumn(),
                       latestMove.getPreviousValue());
        System.out.println("Last move undone.");
    }

    private String getElapsedTime() {
        long elapsedSeconds = getElapsedTimeSeconds();
        long minutes = elapsedSeconds / 60;
        long seconds = elapsedSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    private long getElapsedTimeSeconds() {
        return (System.nanoTime() - startTimeNanos) / 1_000_000_000;
    }

    private int readInteger() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
