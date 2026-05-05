public class TicTacToe {

    public static void main(String[] args) {
        int slot = 5;
        int[] pos = getRowCol(slot);
        System.out.println(pos[0] + " " + pos[1]);
    }

    static int[] getRowCol(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }
}