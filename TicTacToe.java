import java.util.Random;

public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    public static void main(String[] args) {
        computerMove();
    }

    static void computerMove() {
        Random r = new Random();
        while (true) {
            int slot = r.nextInt(9) + 1;
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;
            if (board[row][col] == ' ') {
                board[row][col] = 'O';
                break;
            }
        }
    }
}