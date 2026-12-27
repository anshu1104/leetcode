 

class Solution {
    public int numberOfPairs(int[][] points) {
        int n = points.length;
        int count = 0;

        // Step 1: Sort by x asc, y desc
        Arrays.sort(points, (a, b) -> {
            if (a[0] == b[0]) return b[1] - a[1];
            return a[0] - b[0];
        });

        // Step 2: Sweep for each point as top-left
        for (int i = 0; i < n; i++) {
            int top = points[i][1];
            int bot = -1;  // lowest seen so far (invalid floor)

            for (int j = i + 1; j < n; j++) {
                int y = points[j][1];

                // Step 3: Check if valid
                if (bot < y && y <= top) {
                    count++;
                    bot = y;  // update lowest valid bottom
                    if (top == bot) break;  // collapse to line
                }
            }
        }

        return count;
    }
}
