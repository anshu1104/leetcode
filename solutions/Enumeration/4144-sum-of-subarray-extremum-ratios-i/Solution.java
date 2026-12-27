class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double total = 0;
        for(int i=0;i<n;i++){
            int min = nums[i];
            int max= nums[i];
            for(int j=i;j<n;j++){
                if(nums[j]<min) min = nums[j];
                if(nums[j]>max) max = nums[j];
                total+=(double) max/min;
            }
        }
        return total;
    }
}