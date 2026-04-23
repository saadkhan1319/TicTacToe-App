public class TicTacToe {

    // Initialize the board with '-'
    static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    // Display the board
    static void displayBoard(char[][] board) {
        System.out.println("  0 1 2");
        System.out.println(" -------");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + "| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println(" -------");
    }

    public static void main(String[] args) {
        char[][] board = new char[3][3];

        initializeBoard(board);
        displayBoard(board);
    }
}
