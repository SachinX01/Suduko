import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("          SUDOKU GAME");
        System.out.println("==================================");

        GameHistory gameHistory = new GameHistory();
        boolean running = true;
        while (running) {
            System.out.println("\nSelect Sudoku Board Size:");
            System.out.println("1. 4 x 4");
            System.out.println("2. 6 x 6");
            System.out.println("3. 9 x 9");
            System.out.println("4. View completed games");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInteger(scanner);
            int size;

            switch (choice) {
                case 1:
                    size = 4;
                    break;
                case 2:
                    size = 6;
                    break;
                case 3:
                    size = 9;
                    break;
                case 4:
                    gameHistory.display();
                    continue;
                case 5:
                    running = false;
                    System.out.println("Thank you for playing Sudoku!");
                    continue;
                default:
                    System.out.println("Invalid choice. Please select 1 to 5.");
                    continue;
            }

            SudokuBoard board = new SudokuBoard(size);
            SudokuValidator validator = new SudokuValidator(size);
            CustomStack moveStack = new CustomStack(1000);
            SudokuConsole game = new SudokuConsole(
                    scanner, board, validator, moveStack, gameHistory);
            game.start();
        }

        scanner.close();
    }

    private static int readInteger(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
