class Solution {
    public int minimumCost(int[] cost) {

        Arrays.sort(cost);

        int totalCost = 0;
        int candyCount = 0;

        for (int i = cost.length - 1; i >= 0; i--) {
            candyCount++;
            if (candyCount % 3 == 0) {
                continue;
            }

            totalCost += cost[i];
        }

        return totalCost;
    }
}