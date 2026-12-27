class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        // while (t > 0) {
            while (x < 70 && t >= fastRate) {
                t = t - fastRate;
                x++;

            } while (x >= 70 && t >= slowRate) {
                t = t - slowRate;
                x++;
            }

        //}
        if (x > 100) {
            return 100;
        } else
            return x;
    }
}