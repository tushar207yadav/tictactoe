public class TicTacToe {

    
    public static void makeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    
    public static void displayBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

    public static void main(String[] args) {
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        int row = 1;
        int col = 1;
        char currentPlayer = 'X';

        makeMove(board, row, col, currentPlayer);
        displayBoard(board);
    }
}