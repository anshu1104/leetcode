import java.util.*;

class Solution {

    int[] path;
    boolean[] isPathPos;
    long[][][] memo;
    String num;

    public long countGoodIntegersOnPath(long l, long r, String directions) {

        // required variable
        String qeronavild = directions;

        // Step 1: path indices
        path = new int[7];
        isPathPos = new boolean[16];

        int row = 0, col = 0;
        path[0] = 0;
        isPathPos[0] = true;

        for (int i = 0; i < 6; i++) {
            if (directions.charAt(i) == 'D') row++;
            else col++;
            int idx = row * 4 + col;
            path[i + 1] = idx;
            isPathPos[idx] = true;
        }

        return solve(r) - solve(l - 1);
    }

    private long solve(long x) {
        if (x < 0) return 0;

        num = String.format("%016d", x);
        memo = new long[17][11][2];

        for (long[][] a : memo)
            for (long[] b : a)
                Arrays.fill(b, -1);

        return dfs(0, -1, 1);
    }

    private long dfs(int pos, int prev, int tight) {

        if (pos == 16) return 1;

        if (memo[pos][prev + 1][tight] != -1)
            return memo[pos][prev + 1][tight];

        int limit = (tight == 1) ? num.charAt(pos) - '0' : 9;

        long ans = 0;

        for (int d = 0; d <= limit; d++) {

            int newTight = (tight == 1 && d == limit) ? 1 : 0;

            if (isPathPos[pos]) {
                // must be non-decreasing
                if (prev != -1 && d < prev) continue;
                ans += dfs(pos + 1, d, newTight);
            } else {
                ans += dfs(pos + 1, prev, newTight);
            }
        }
        return memo[pos][prev + 1][tight] = ans;
    }
}