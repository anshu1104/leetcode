class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int curr = 0;
        int ans = 0;
        for (int i = 0; i < costs.length; i++) {
            curr = curr + costs[i];
            if (curr <= coins)
                ans++;
            else
                break;

        }
        return ans;
    }
}