
import java.util.Scanner;
import java.util.Random;

class TicTacToe {

    static char[] board = {'1','2','3','4','5','6','7','8','9'};

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    // Display board
    static void displayBoard() {
        System.out.println();
        System.out.println(board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("--+---+--");
        System.out.println(board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("--+---+--");
        System.out.println(board[6] + " | " + board[7] + " | " + board[8]);
    }

    // Player move
    static void playerMove() {
        int pos;

        while (true) {
            System.out.print("Enter position (1-9): ");
            pos = sc.nextInt();

            if (pos >= 1 && pos <= 9 &&
                board[pos - 1] != 'X' &&
                board[pos - 1] != 'O') {

                board[pos - 1] = 'X';
                break;
            } else {
                System.out.println("Invalid position! Try again.");
            }
        }
    }

    // Computer move
    static void computerMove() {
        int pos;

        while (true) {
            pos = random.nextInt(9);

            if (board[pos] != 'X' && board[pos] != 'O') {
                board[pos] = 'O';
                break;
            }
        }

        System.out.println("Computer selected: " + (pos + 1));
    }

    // Check winner
    static boolean checkWinner() {

        int[][] win = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };

        for (int i = 0; i < win.length; i++) {

            if (board[win[i][0]] == board[win[i][1]] &&
                board[win[i][1]] == board[win[i][2]]) {

                return true;
            }
        }

        return false;
    }

    // Check draw
    static boolean checkDraw() {
        for (int i = 0; i < 9; i++) {
            if (board[i] != 'X' && board[i] != 'O') {
                return false;
            }
        }
        return true;
    }

    // Start game
    static void startGame() {

        while (true) {

            displayBoard();

            playerMove();

            if (checkWinner()) {
                displayBoard();
                System.out.println("You Win!");
                break;
            }

            if (checkDraw()) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }

            computerMove();

            if (checkWinner()) {
                displayBoard();
                System.out.println("Computer Wins!");
                break;
            }

            if (checkDraw()) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("TIC TAC TOE");
        System.out.println("You = X | Computer = O");

        startGame();
    }
}