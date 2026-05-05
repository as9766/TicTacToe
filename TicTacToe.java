public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    public static void main(String[] args) {
        placeMove(1, 1, 'X');
        System.out.println(board[1][1]);
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}