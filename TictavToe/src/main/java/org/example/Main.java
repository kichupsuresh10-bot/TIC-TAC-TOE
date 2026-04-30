public class TicTacToe {

    // Function to initialize the board
    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Function to print the board
    public static void printBoard(char[][] board) {
        System.out.println("Current Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Move to next row
        }
    }

    public static void main(String[] args) {
        char[][] board = new char[3][3];

        initializeBoard(board);  // UC1: Initialize
        printBoard(board);       // UC1: Display
    }
}
