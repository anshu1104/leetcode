class Solution {

    int[] dp;

    public String stoneGameIII(int[] stoneValue) {

        dp = new int[stoneValue.length];
        Arrays.fill(dp, -1);

        int a = Solve(stoneValue, 0);

        if (a > 0) return "Alice";
        else if (a < 0) return "Bob";
        return "Tie";
    }

    public int Solve(int[] stoneValue, int i) {
        int n = stoneValue.length;

        if (i >= n) return 0;

        if (dp[i] != -1)
            return dp[i];

        int result = stoneValue[i] - Solve(stoneValue, i + 1);

        if (i + 1 < n)
            result = Math.max(result,
                    stoneValue[i] + stoneValue[i + 1] - Solve(stoneValue, i + 2));

        if (i + 2 < n)
            result = Math.max(result,
                    stoneValue[i] + stoneValue[i + 1] + stoneValue[i + 2] - Solve(stoneValue, i + 3));

        dp[i] = result;

        return dp[i];
    }
}