package StriverATZ.StackQueues.hard;

public class CelebrityProblem {
    public int celebrity(int[][] M) {
        int n = M.length;
        boolean check, pass;
        for (int i = 0; i < n; i++) {
            check = true;
            for (int j = 0; j < n; j++) {
                if (M[i][j] == 1) {
                    check = false;
                    break;
                }
            }
            if (!check) continue;


            pass = true;
            for (int j = 0; j < n; j++) {
                if (j != i && M[j][i] == 0) {
                    pass = false;
                    break;
                }
            }
            if (pass) return i;

        }

        return -1;
    }
}
