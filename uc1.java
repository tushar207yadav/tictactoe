public class TicTacToe {

    public static char[][] createBoard() {
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' '; // empty cell
            }
        }

        return board;
    }

 
    public static void displayBoard(char[][] board) {
        System.out.println("\nTic-Tac-Toe Board:\n");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                
                if (j < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

  
    public static void main(String[] args) {
        char[][] board = createBoard();
        displayBoard(board);
    }
}