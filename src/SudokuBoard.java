import java.util.Random;

public class SudokuBoard {
    private static final Random RANDOM = new Random();

    private final int size;
    private final int[][] originalBoard;
    private final int[][] board;

    public SudokuBoard(int size) {
        if (size != 4 && size != 6 && size != 9) {
            throw new IllegalArgumentException("Board size must be 4, 6 or 9.");
        }

        this.size = size;
        this.originalBoard = createPuzzle(size);
        this.board = new int[size][size];
        reset();
    }

    private int[][] createPuzzle(int size) {
        int[][][] puzzles;

        if (size == 4) {
            puzzles = new int[][][] {
                {
                    {1, 0, 0, 4},
                    {0, 4, 1, 0},
                    {2, 0, 4, 0},
                    {4, 0, 0, 1}
                },
                {
                    {0, 2, 3, 0},
                    {3, 0, 0, 2},
                    {0, 1, 4, 0},
                    {4, 0, 0, 1}
                },
                {
                    {1, 0, 3, 0},
                    {0, 4, 0, 2},
                    {2, 0, 0, 3},
                    {0, 3, 2, 0}
                },
                {
                    {0, 2, 0, 4},
                    {3, 0, 1, 0},
                    {0, 1, 4, 0},
                    {4, 0, 0, 1}
                }
            };
        } else if (size == 6) {
            puzzles = new int[][][] {
                {
                    {1, 2, 3, 0, 5, 0},
                    {0, 5, 0, 1, 0, 3},
                    {2, 0, 4, 0, 6, 0},
                    {0, 6, 0, 2, 0, 4},
                    {3, 0, 5, 0, 1, 0},
                    {0, 1, 0, 3, 0, 5}
                },
                {
                    {0, 2, 0, 4, 0, 6},
                    {4, 0, 6, 0, 2, 0},
                    {0, 3, 4, 0, 0, 1},
                    {5, 0, 0, 2, 0, 4},
                    {0, 4, 0, 6, 1, 0},
                    {6, 0, 2, 0, 4, 0}
                },
                {
                    {1, 2, 0, 0, 5, 0},
                    {0, 5, 6, 0, 2, 0},
                    {2, 0, 0, 5, 0, 1},
                    {0, 6, 1, 0, 3, 4},
                    {3, 0, 5, 6, 0, 2},
                    {6, 0, 0, 3, 4, 0}
                },
                {
                    {0, 2, 3, 0, 0, 6},
                    {4, 5, 0, 1, 0, 0},
                    {0, 3, 0, 0, 6, 1},
                    {5, 0, 1, 2, 0, 4},
                    {3, 4, 0, 6, 1, 0},
                    {0, 1, 2, 0, 4, 5}
                }
            };
        } else {
            puzzles = new int[][][] {
                {
                    {5, 3, 0, 0, 7, 0, 0, 0, 0},
                    {6, 0, 0, 1, 9, 5, 0, 0, 0},
                    {0, 9, 8, 0, 0, 0, 0, 6, 0},
                    {8, 0, 0, 0, 6, 0, 0, 0, 3},
                    {4, 0, 0, 8, 0, 3, 0, 0, 1},
                    {7, 0, 0, 0, 2, 0, 0, 0, 6},
                    {0, 6, 0, 0, 0, 0, 2, 8, 0},
                    {0, 0, 0, 4, 1, 9, 0, 0, 5},
                    {0, 0, 0, 0, 8, 0, 0, 7, 9}
                },
                {
                    {5, 0, 0, 6, 0, 8, 0, 0, 2},
                    {0, 7, 2, 0, 9, 0, 3, 4, 0},
                    {1, 0, 8, 3, 0, 2, 5, 0, 7},
                    {8, 5, 0, 7, 0, 1, 0, 2, 3},
                    {0, 2, 6, 0, 5, 0, 7, 9, 0},
                    {7, 1, 0, 9, 2, 0, 8, 0, 6},
                    {9, 0, 1, 5, 0, 7, 2, 0, 4},
                    {2, 8, 7, 0, 1, 9, 0, 3, 5},
                    {3, 0, 5, 2, 8, 0, 1, 7, 9}
                },
                {
                    {0, 3, 4, 0, 7, 0, 9, 1, 0},
                    {6, 0, 2, 1, 0, 5, 0, 4, 8},
                    {1, 9, 0, 3, 4, 0, 5, 6, 0},
                    {8, 0, 9, 0, 6, 1, 4, 0, 3},
                    {4, 2, 0, 8, 5, 3, 0, 9, 1},
                    {0, 1, 3, 9, 0, 4, 8, 5, 0},
                    {9, 6, 1, 0, 3, 7, 2, 0, 4},
                    {2, 0, 7, 4, 1, 0, 6, 3, 5},
                    {3, 4, 5, 2, 0, 6, 0, 7, 9}
                },
                {
                    {5, 3, 0, 6, 0, 8, 9, 0, 2},
                    {6, 0, 2, 1, 9, 0, 3, 4, 0},
                    {0, 9, 8, 3, 4, 2, 0, 6, 7},
                    {8, 5, 9, 0, 6, 1, 4, 2, 0},
                    {4, 2, 6, 8, 0, 3, 7, 0, 1},
                    {7, 0, 3, 9, 2, 4, 8, 5, 6},
                    {9, 6, 0, 5, 3, 7, 2, 8, 4},
                    {2, 8, 7, 4, 1, 9, 0, 3, 5},
                    {3, 4, 5, 2, 8, 6, 1, 0, 9}
                }
            };
        }

        return puzzles[RANDOM.nextInt(puzzles.length)];
    }

    public int getSize() {
        return size;
    }

    public int getValue(int row, int column) {
        return board[row][column];
    }

    public int[][] getBoard() {
        return board;
    }

    public boolean isOriginalCell(int row, int column) {
        return originalBoard[row][column] != 0;
    }

    public boolean isFull() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (board[row][column] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public void setValue(int row, int column, int value) {
        board[row][column] = value;
    }

    public void reset() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                board[row][column] = originalBoard[row][column];
            }
        }
    }

    public void display() {
        System.out.println();
        printHorizontalBorder();
        int boxRows = SudokuRules.getBoxRows(size);
        int boxColumns = SudokuRules.getBoxColumns(size);

        for (int row = 0; row < size; row++) {
            System.out.printf("%2d |", row + 1);

            for (int column = 0; column < size; column++) {
                int value = board[row][column];
                String cell = value == 0 ? "." : Integer.toString(value);
                System.out.printf(" %s ", cell);

                if ((column + 1) % boxColumns == 0) {
                    System.out.print("|");
                }
            }

            System.out.println();
            if ((row + 1) % boxRows == 0) {
                printHorizontalBorder();
            }
        }

        System.out.print("    ");
        for (int column = 1; column <= size; column++) {
            System.out.printf(" %d ", column);
            if (column % boxColumns == 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
        System.out.println("    (.) represents an empty cell.");
    }

    private void printHorizontalBorder() {
        System.out.print("   +");
        int boxRows = SudokuRules.getBoxRows(size);
        int boxColumns = SudokuRules.getBoxColumns(size);
        for (int box = 0; box < boxRows; box++) {
            for (int cell = 0; cell < boxColumns * 3; cell++) {
                System.out.print("-");
            }
            System.out.print("+");
        }
        System.out.println();
    }
}
