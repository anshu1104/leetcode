 class Solution {
    public int findClosest(int x, int y, int z) {
        int dist1 = Math.abs(x - z);
        int dist2 = Math.abs(y - z);

        if (dist1 < dist2) {
            return 1;   // Person 1 is closer
        } else if (dist2 < dist1) {
            return 2;   // Person 2 is closer
        } else {
            return 0;   // Both are equally close
        }
    }
}
