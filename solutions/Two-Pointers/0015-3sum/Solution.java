// triple loops-->TC = O(n³)
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {

//         List<List<Integer>> ans = new ArrayList<>();

//         Arrays.sort(nums);

//         for (int i = 0; i < nums.length; i++) {
//             for (int j = i + 1; j < nums.length; j++) {
//                 for (int k = j + 1; k < nums.length; k++) {

//                     if (nums[i] + nums[j] + nums[k] == 0) {

//                         List<Integer> temp = new ArrayList<>();
//                         temp.add(nums[i]);
//                         temp.add(nums[j]);
//                         temp.add(nums[k]);

//                         if (!ans.contains(temp)) {
//                             ans.add(temp);
//                         }
//                     }
//                 }
//             }
//         }

//         return ans;
//     }
// }


class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) { // duplicate i skip
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    ans.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                    // duplicate left skip
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    // duplicate right skip
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } 
                else if (sum < 0)  left++; 
                else right--;
            }
        }
        return ans;
    }
}