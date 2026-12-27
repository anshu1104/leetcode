class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = 1000000007; //Agar ans = 1234567890123456 (bohot bada number)

// ans % 1000000007 = 259259266

// Ye chhota number hai jo safely store ho jaata hai aur correct answer hota hai.

// \U0001f449 Isliye hum int MOD = 1000000007; use karte hain aur har calculation ke baad % MOD lagate hain.
        long[] dp = new long[n + 1];  // dp[i] = number of new people who learn secret on day i
        dp[1] = 1;  // Day 1 -> 1 person knows
        
        long sharing = 0; // track how many are sharing
        for (int day = 2; day <= n; day++) {
            // Add people who become eligible to share today
            if (day - delay >= 1) {
                sharing = (sharing + dp[day - delay]) % MOD;
            }
            // Remove people who forget today
            if (day - forget >= 1) {
                sharing = (sharing - dp[day - forget] + MOD) % MOD;
            }
            // Today's new learners
            dp[day] = sharing;
        }
        
        // Count people who still remember at day n
        long ans = 0;
        for (int i = n - forget + 1; i <= n; i++) {
            if (i >= 1) ans = (ans + dp[i]) % MOD;
        }
        return (int) ans;
    }
}