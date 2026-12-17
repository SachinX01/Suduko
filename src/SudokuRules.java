public final class SudokuRules {
    private SudokuRules() {
    }

    public static int getBoxRows(int size) {
        for (int rows = (int) Math.sqrt(size); rows > 1; rows--) {
            if (size % rows == 0) {
                return rows;
            }
        }
        throw new IllegalArgumentException("Board size must have rectangular boxes.");
    }

    public static int getBoxColumns(int size) {
        return size / getBoxRows(size);
    }
}
