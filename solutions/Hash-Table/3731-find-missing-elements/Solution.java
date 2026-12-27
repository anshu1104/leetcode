class Solution {
    public List<Integer> findMissingElements(int[] nums) {
      
        int n = nums.length;
        Arrays.sort(nums);
        int a = nums[0];
        int b = nums[n-1];
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = a; i <= b; i++) {
            boolean found = false;

            for (int num : nums) {
                if (num == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                ans.add(i);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}