class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        solve(nums, used, temp, ans);

        return ans;
    }

    public void solve(int[] nums, boolean[] used,List<Integer> temp,List<List<Integer>> ans) {

        // Base case
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Try every number
        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);
            used[i] = true;

            // Explore
            solve(nums, used, temp, ans);

            // Backtrack
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}
