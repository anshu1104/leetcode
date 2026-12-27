class Solution {

    int[][] dp;

    private int solve(int row, int col) {

        if (col == 0 || col == row) {
            return 1;
        }

        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        return dp[row][col] =
                solve(row - 1, col - 1) +
                solve(row - 1, col);
    }

    public List<List<Integer>> generate(int numRows) {

        dp = new int[numRows][numRows];

        for (int i = 0; i < numRows; i++) {
            Arrays.fill(dp[i], -1);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                row.add(solve(i, j));
            }

            ans.add(row);
        }

        return ans;
    }
}