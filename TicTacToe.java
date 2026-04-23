import java.util.Scanner;

public class TicTacToe {
    
    // Game state variables
    static int currentPlayer;
    static char player1Symbol;
    static char player2Symbol;
    static Scanner scanner = new Scanner(System.in);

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

    // UC3: Get user input for slot number (1-9)
    static int getUserInput() {
        int slotNumber = -1;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Player " + currentPlayer + ", enter slot number (1-9): ");
                slotNumber = scanner.nextInt();

                // Validate input is between 1 and 9
                if (slotNumber >= 1 && slotNumber <= 9) {
                    validInput = true;
                } else {
                    System.out.println("Invalid input! Please enter a number between 1 and 9.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid integer between 1 and 9.");
                scanner.nextLine(); // Clear invalid input from buffer
            }
        }

        return slotNumber;
    }

    // UC4: Convert slot number (1-9) to row and column indices
    // Theoretical Concepts: Zero-based Indexing, Mathematical Mapping, Division and Modulo
    static int[] convertSlotToIndices(int slot) {
        int row = (slot - 1) / 3;  // Integer division: 1-3 -> 0, 4-6 -> 1, 7-9 -> 2
        int col = (slot - 1) % 3;  // Modulo: gives remainder 0, 1, or 2
        return new int[]{row, col};
    }

    // UC5: Validate if the move is valid (bounds checking and cell must be empty)
    // Theoretical Concepts: Conditional Logic, Boundary Checking, Defensive Programming
    static boolean isValidMove(char[][] board, int row, int col) {
        // Check if row and column are within bounds (0-2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Row and column must be between 0 and 2.");
            return false;
        }

        // Check if the cell is empty
        if (board[row][col] != '-') {
            System.out.println("Invalid move! Cell is already occupied.");
            return false;
        }

        return true;
    }

    // UC6: Update the board with the given symbol
    // Theoretical Concepts: State Update, Array Indexing, Reusable Methods
    static void updateBoard(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
        System.out.println("Move accepted! Placing " + symbol + " at Row " + row + ", Col " + col);
    }

    // UC7: Generate a random valid move for the computer
    // Theoretical Concepts: Random Generation, Loop Until Valid, Logic Reuse
    static int[] getComputerMove(char[][] board) {
        int slot;
        int row = 0, col = 0;
        boolean validMove = false;

        while (!validMove) {
            // Generate random slot between 1 and 9
            slot = (int) (Math.random() * 9) + 1;
            
            // Convert slot to row and column
            int[] indices = convertSlotToIndices(slot);
            row = indices[0];
            col = indices[1];

            // Check if move is valid (reuses UC5 logic)
            if (board[row][col] == '-') {
                validMove = true;
            }
        }

        return new int[]{row, col};
    }

    public static void main(String[] args) {
        char[][] board = new char[3][3];

        // Perform toss and assign symbols
        int tosResult = performToss();
        assignSymbols(tosResult);
        displayGameStart();

        initializeBoard(board);
        displayBoard(board);

        // UC3: Get user input
        int userSlot = getUserInput();
        System.out.println("Player " + currentPlayer + " selected slot: " + userSlot);

        // UC4: Convert slot to row and column
        int[] indices = convertSlotToIndices(userSlot);
        int row = indices[0];
        int col = indices[1];
        System.out.println("Converted to Row: " + row + ", Column: " + col);

        // UC5: Validate the move
        if (isValidMove(board, row, col)) {
            // UC6: Update the board with the player's symbol
            char symbol = (currentPlayer == 1) ? player1Symbol : player2Symbol;
            updateBoard(board, row, col, symbol);
            displayBoard(board);
        } else {
            System.out.println("Move rejected!");
        }

        // UC7: Demonstrate computer move
        System.out.println("\n========== COMPUTER TURN ==========");
        int computerPlayer = (currentPlayer == 1) ? 2 : 1;
        System.out.println("Player " + computerPlayer + " is making a move...");
        
        int[] computerIndices = getComputerMove(board);
        int compRow = computerIndices[0];
        int compCol = computerIndices[1];
        
        char computerSymbol = (computerPlayer == 1) ? player1Symbol : player2Symbol;
        updateBoard(board, compRow, compCol, computerSymbol);
        displayBoard(board);
        System.out.println("===================================\n");
    }
}
