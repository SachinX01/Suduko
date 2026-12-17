public class GameHistory {
    private static class Node {
        private final int boardSize;
        private final long completionTimeSeconds;
        private Node next;

        private Node(int boardSize, long completionTimeSeconds) {
            this.boardSize = boardSize;
            this.completionTimeSeconds = completionTimeSeconds;
        }
    }

    private Node head;
    private Node tail;
    private int gameCount;

    public void addGame(int boardSize, long completionTimeSeconds) {
        Node game = new Node(boardSize, completionTimeSeconds);
        if (head == null) {
            head = game;
        } else {
            tail.next = game;
        }
        tail = game;
        gameCount++;
    }

    public void display() {
        if (head == null) {
            System.out.println("No completed games yet.");
            return;
        }

        System.out.println("\nRecent completed games:");
        Node current = head;
        int gameNumber = 1;
        while (current != null) {
            long minutes = current.completionTimeSeconds / 60;
            long seconds = current.completionTimeSeconds % 60;
            System.out.printf("%d. %dx%d - %02d:%02d%n",
                    gameNumber, current.boardSize, current.boardSize, minutes, seconds);
            current = current.next;
            gameNumber++;
        }
        System.out.println("Total completed games: " + gameCount);
    }
}
