// class Solution {
//     public int coinChange(int[] coins, int amount) {
//         int[] dp = new int[amount + 1];

//         Arrays.fill(dp, amount + 1); // acts like infinity
//         dp[0] = 0;

//         for (int i = 1; i <= amount; i++) {
//             for (int coin : coins) {
//                 if (i >= coin) {
//                     dp[i] = Math.min(dp[i], dp[i - coin] + 1);
//                 }
//             }
//         }

//         return dp[amount] > amount ? -1 : dp[amount];
//     }
// }
class Solution {
    public int coinChange(int [] coins,int amount){
        if (amount == 0) return 0;
        int [][] dp = new int [coins.length][amount+1];
        int ans = helper(0,amount,coins,dp);
        return (ans != Integer.MAX_VALUE) ? ans : -1;
    }
    private int helper(int i,int amount,int[]coins,int[][]dp){
            if(i==coins.length){
                if(amount == 0) return 0;
                else return Integer.MAX_VALUE;
            }
            if(dp[i][amount] != 0) return dp[i][amount];
            int skip = helper(i+1,amount,coins,dp);
            if (amount<coins[i]) return dp[i][amount]=skip;
            int take = helper (i,amount-coins[i],coins,dp);
            int pick = (take == Integer.MAX_VALUE) ? take : take +1;
            return dp[i][amount] = Math.min(skip,pick);
    }

}
