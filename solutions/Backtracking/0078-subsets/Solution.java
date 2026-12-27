class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        BT(temp, nums, 0);
        return ans;

    }

    void BT(List<Integer> temp, int[] nums, int start) {
        if (nums.length == start) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[start]);
        BT(temp, nums, start + 1);
        temp.remove(temp.size() - 1);
        BT(temp, nums, start + 1);

    }
}