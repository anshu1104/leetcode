class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        BT(nums,0,ans);
        return ans;
    }
    private void BT(int nums[],int start,List<List<Integer>>ans){
        if(start == nums.length){
            List<Integer> temp = new ArrayList<>();
            for(int num:nums) temp.add(num);
            ans.add(temp);
            return;
        }
       
        Set<Integer> seen = new HashSet<>();

        for (int i = start; i < nums.length; i++) {

            if (seen.contains(nums[i])) {
                continue;
            }
            seen.add(nums[i]);
            swap(nums, start, i);
            BT(nums, start + 1, ans);
            swap(nums, start, i);
        }
    }
    private void swap(int []nums,int i,int j){
        int temp = nums[i];
        nums[i]= nums[j];
        nums[j]= temp;
    }
}