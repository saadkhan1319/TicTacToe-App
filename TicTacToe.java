public class TicTacToe {
    
    // Game state variables
    static int currentPlayer;
    static char player1Symbol;
    static char player2Symbol;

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

    // Perform a random toss (0 = Player 1 starts, 1 = Player 2 starts)
    static int performToss() {
        return (int) (Math.random() * 2);
    }

    // Assign symbols based on toss result
    static void assignSymbols(int tosResult) {
        if (tosResult == 0) {
            // Player 1 starts
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            // Player 2 starts
            currentPlayer = 2;
            player1Symbol = 'O';
            player2Symbol = 'X';
        }
    }

    // Display game start information
    static void displayGameStart() {
        System.out.println("\n========== GAME START ==========");
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
        System.out.println("Current Player: Player " + currentPlayer);
        System.out.println("================================\n");
    }

    public static void main(String[] args) {
        char[][] board = new char[3][3];

        // Perform toss and assign symbols
        int tosResult = performToss();
        assignSymbols(tosResult);
        displayGameStart();

        initializeBoard(board);
        displayBoard(board);
    }
}
