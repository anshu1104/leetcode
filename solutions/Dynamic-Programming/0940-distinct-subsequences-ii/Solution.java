class Solution {
    public int distinctSubseqII(String s) {
        int n = s.length();
        int MOD = 1_000_000_007;

        long[] prev = new long[26];
        long[] curr = new long[26];

        for (int i = 0; i < n; i++) {
            curr = prev.clone();

            int ch = s.charAt(i) - 'a';

            long total = 1;

            for (int j = 0; j < 26; j++) {
                total = (total + prev[j]) % MOD;
            }

            curr[ch] = total;

            prev = curr;
        }

        long ans = 0;

        for (int i = 0; i < 26; i++) {
            ans = (ans + prev[i]) % MOD;
        }

        return (int) ans;
    }
}