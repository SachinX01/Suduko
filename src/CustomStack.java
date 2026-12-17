public class CustomStack {
    private final Move[] items;
    private int top;

    public CustomStack(int capacity) {
        items = new Move[capacity];
        top = -1;
    }

    // PUSH: add a move to the top of the stack.
    public boolean push(Move move) {
        if (top == items.length - 1) {
            return false;
        }
        items[++top] = move;
        return true;
    }

    // POP: remove and return the most recent move.
    public Move pop() {
        if (isEmpty()) {
            return null;
        }
        Move move = items[top];
        items[top--] = null;
        return move;
    }

    // PEEK: view the latest move without removing it.
    public Move peek() {
        return isEmpty() ? null : items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void clear() {
        while (!isEmpty()) {
            items[top--] = null;
        }
    }
}
