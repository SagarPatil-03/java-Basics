
import java.util.*;

class NQueen {

    static List<List<String>> result = new ArrayList<>();

    static void solve(int row, int n, char[][] board,
                      boolean[] col, boolean[] diag1,
                      boolean[] diag2) {

        if (row == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            result.add(temp);
            return;
        }

        for (int c = 0; c < n; c++) {

            int d1 = row - c + n - 1;
            int d2 = row + c;

            if (col[c] || diag1[d1] || diag2[d2]) {
                continue;
            }

            board[row][c] = 'Q';
            col[c] = true;
            diag1[d1] = true;
            diag2[d2] = true;

            solve(row + 1, n, board, col, diag1, diag2);

            board[row][c] = '.';
            col[c] = false;
            diag1[d1] = false;
            diag2[d2] = false;
        }
    }

    public static void main(String[] args) {

        int n = 4;

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2 * n - 1];
        boolean[] diag2 = new boolean[2 * n - 1];

        solve(0, n, board, col, diag1, diag2);

        for (List<String> solution : result) {
            for (String s : solution) {
                System.out.println(s);
            }
            System.out.println();
        }

        System.out.println("Total Solutions: " + result.size());
    }
}
// ask By infosys VIMP Problem .