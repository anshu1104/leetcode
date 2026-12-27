class Solution {
    public int makeTheIntegerZero(int num1, int num2) {
            for (int k = 1; k <= 60; k++) {   // yahan correction kiya
            long target = (long) num1 - (long) k * num2; // use long to avoid overflow
            
            if (target < 0) continue; // target negative hua toh skip

            int setBits = Long.bitCount(target); // binary me set bits count
            if (setBits <= k && k <= target) {
                return k; // minimum k mila
            }
        }
        return -1; // not possible
    }
}