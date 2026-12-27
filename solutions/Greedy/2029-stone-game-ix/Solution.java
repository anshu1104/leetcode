class Solution {
    public boolean stoneGameIX(int[] stones) {
        int c0 = 0;
        int c1 = 0;
        int c2 = 0;

        for (int stone : stones) {
            int remainder = stone % 3;

            if (remainder == 0)
                c0++;
            else if (remainder == 1)
                c1++;
            else
                c2++;
        }

        if (c1 == 0 || c2 == 0) {
            return Math.max(c1, c2) > 2 && c0 % 2 == 1;
        } else {
            return c0 % 2 == 0 || Math.abs(c1 - c2) > 2;
        }
    }
}