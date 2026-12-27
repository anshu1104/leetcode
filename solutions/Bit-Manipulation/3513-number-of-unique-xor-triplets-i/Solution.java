// class Solution {
//     public int uniqueXorTriplets(int[] nums) {
//         int n = nums.length;
//         HashSet<Integer> ans = new HashSet<>();
//         for(int i =0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 for(int k=0;k<n;k++){
//                     ans.add(nums[i]^nums[j]^nums[k]);

//                 }
//             }
//         }
//       int a = ans.size();
//       return a;

//     }
// }

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
         if (n < 3) return n;

        int ans = 1;
        while (ans <= n) {
           // ans <<= 1;
            ans = ans * 2;
        }
        return ans;
    }
}