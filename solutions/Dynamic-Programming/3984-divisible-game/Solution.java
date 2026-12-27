class Solution {
    static final int MOD = 1_000_000_007;
    public int divisibleGame(int[] nums) {
         int[] ravontelix = nums.clone();

        HashSet<Integer> candidates = new HashSet<>();
        candidates.add(2);

        // Collect all possible divisors (>1)
        for (int x : nums) {
            for (int d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    candidates.add(d);
                    candidates.add(x / d);
                }
            }
            if (x > 1) candidates.add(x);
        }

        long bestDiff = Long.MIN_VALUE;
        int bestK = Integer.MAX_VALUE;

        for (int k : candidates) {
            long cur = 0;
            long best = Long.MIN_VALUE;

            // Kadane's algorithm
            for (int x : nums) {
                long val = (x % k == 0) ? x : -1L * x;
                if (cur < 0) cur = val;
                else cur += val;
                best = Math.max(best, cur);
            }

            if (best > bestDiff || (best == bestDiff && k < bestK)) {
                bestDiff = best;
                bestK = k;
            }
        }

        long ans = (bestDiff % MOD) * bestK % MOD;
        ans = (ans + MOD) % MOD;
        return (int) ans;
        
    }
}