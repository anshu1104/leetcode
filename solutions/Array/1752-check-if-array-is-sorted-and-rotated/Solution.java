class Solution {
    public boolean check(int[] nums) {
     int a = nums.length;
     int b = 0;
     for (int i =0;i<a;i++){
        if(nums[i]> nums[(i+1) % a]){
            b++;
        }
     }
     return b<=1;

    }
}