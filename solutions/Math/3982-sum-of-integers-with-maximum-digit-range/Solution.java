class Solution {
    public int maxDigitRange(int[] nums) {
        int maxrange =0;
        int sum=0;
        for(int n: nums){
            int range = findrange(n);
            maxrange = Math.max(maxrange,range);
        }
        for(int n : nums){
            if(findrange(n)==maxrange){
                sum=sum+n;
            }
        }
        return sum;
    }
    public int findrange(int n){
        int max = 0;
        int min = 9;
        while(n>0){
            int digit = n%10;
            max = Math.max(max,digit);
            min = Math.min(min,digit);
            n = n/10;
        }
        return max - min ;
    }
}