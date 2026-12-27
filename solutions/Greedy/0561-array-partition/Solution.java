class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int a = nums.length;
        int b =0;
        for(int i=0;i<a;i+=2){
            b = b + nums[i];
        }
        return b;
    }
}