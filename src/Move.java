public class Move {
    private final int row;
    private final int column;
    private final int previousValue;
    private final int newValue;

    public Move(int row, int column, int previousValue, int newValue) {
        this.row = row;
        this.column = column;
        this.previousValue = previousValue;
        this.newValue = newValue;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getPreviousValue() {
        return previousValue;
    }

    public int getNewValue() {
        return newValue;
    }
}
