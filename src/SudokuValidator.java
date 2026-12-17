public class SudokuValidator {
    private final int size;

    public SudokuValidator(int size) {
        SudokuRules.getBoxRows(size);
        this.size = size;
    }

    public boolean isValidMove(int[][] board, int row, int column, int number) {
        if (number < 1 || number > size) {
            return false;
        }

        // Every board size checks its row and column.
        for (int i = 0; i < size; i++) {
            if (i != column && board[row][i] == number) {
                return false;
            }
            if (i != row && board[i][column] == number) {
                return false;
            }
        }

        int boxRows = SudokuRules.getBoxRows(size);
        int boxColumns = SudokuRules.getBoxColumns(size);
        int boxStartRow = (row / boxRows) * boxRows;
        int boxStartColumn = (column / boxColumns) * boxColumns;

        for (int r = boxStartRow; r < boxStartRow + boxRows; r++) {
            for (int c = boxStartColumn; c < boxStartColumn + boxColumns; c++) {
                if ((r != row || c != column) && board[r][c] == number) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isCompleteAndValid(int[][] board) {
        if (board == null || board.length != size) {
            return false;
        }

        for (int row = 0; row < size; row++) {
            if (board[row] == null || board[row].length != size) {
                return false;
            }
            for (int column = 0; column < size; column++) {
                int number = board[row][column];
                if (number < 1 || number > size || !isValidMove(board, row, column, number)) {
                    return false;
                }
            }
        }
        return true;
    }
}
