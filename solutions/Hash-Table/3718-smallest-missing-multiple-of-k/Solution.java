class Solution {
    public int missingMultiple(int[] nums, int k) {
        int n =nums.length;
        HashSet<Integer> ans = new HashSet<>();
        for(int i =0;i<n;i++){
            if(nums[i]%k==0){
                ans.add(nums[i]);
            }
        }
       int max = ans.isEmpty() ? k : Collections.max(ans);
    //    if (!ans.contains(k)) return k;
    //    else {
    //      return max +k;
    //    }
    int x=k;

        while (ans.contains(x)) {
            x += k;
        }
        return x;
    }
}