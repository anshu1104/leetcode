// once again copy code
class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // bonus[i]
        int[] bonus = new int[n];

        for (int i = 0; i < n; i++) { 
            int factorI = items[i][0];

            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % factorI == 0) {
                    bonus[i]++;
                }
            }
        }

        // dp[c] = maximum reward obtained
        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {

            int cost = items[i][1];
            int value = 1 + bonus[i];

            for (int b = budget; b >= cost; b--) {
                dp[b] = Math.max(
                    dp[b],
                    dp[b - cost] + value
                );
            }
        }

        int ans = 0;

        for (int spent = 0; spent <= budget; spent++) {

            int reward = dp[spent];

            int remaining = budget - spent;

            int extraCopies = remaining / minPrice;

            ans = Math.max(ans,reward + extraCopies);
        }

        return ans;
    }
}