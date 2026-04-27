import java.util.Random;

public class TicTacToe {

    static char humanPlayer;
    static char computerPlayer;
    static char currentPlayer;

  
    public static char[][] createBoard() {
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        return board;
    }

 
    public static void displayBoard(char[][] board) {
        System.out.println("\nTic-Tac-Toe Board:\n");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

   
    public static void tossAndAssign() {
        Random random = new Random();
        int toss = random.nextInt(2); // 0 or 1

        if (toss == 0) {
            humanPlayer = 'X';
            computerPlayer = 'O';
            currentPlayer = humanPlayer;
            System.out.println("You won the toss!");
        } else {
            humanPlayer = 'O';
            computerPlayer = 'X';
            currentPlayer = computerPlayer;
            System.out.println("Computer won the toss!");
        }

        System.out.println("You are: " + humanPlayer);
        System.out.println("Computer is: " + computerPlayer);
        System.out.println("First turn: " + currentPlayer);
    }

  
    public static void main(String[] args) {
        char[][] board = createBoard();
        displayBoard(board);

      
        tossAndAssign();
    }
}