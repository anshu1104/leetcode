class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        // long arr[]= new long[n];
        // for(int i=0;i<n;i++){
        //     arr[i]= equalsum(nums[i]);
        // }
        // long count=0;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if((j-i)>= d && arr[i]==arr[j]){
        //             count++;
        //         }
        //     }
        // }
        // return count;
        long []freq = new long[100];
        long count=0;
        for(int j=d;j<n;j++){
            int leftsum = equalsum(nums[j-d]);
            freq[leftsum]++;
            int rightsum = equalsum(nums[j]);
            count = count + freq[rightsum];
        }

        
    return count;
        
    }
    public int equalsum(int a){
        int  sum=0;
        while(a>0){
             int dig = a %10;
             sum= dig+sum;
             a=a/10;
        }
        return sum;
    }
}