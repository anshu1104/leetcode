// class Solution {
//     public int removeDuplicates(int[] nums) {
//         if (nums.length == 0) return 0;
        
//         int i = 0;
//         for (int j = 1; j < nums.length; j++) {
//             if (nums[j] != nums[i]) {
//                 i++;
//                 nums[i] = nums[j];
//             }
//         }
//         return i + 1;
//     }
// }
class Solution{
    public int removeDuplicates(int[] nums){
        HashMap<Integer,Integer> ans =new HashMap<>();
        int a =0;
        for(int i= 0;i<nums.length;i++){
            if(!ans.containsKey(nums[i])){
                ans.put(nums[i],1);
                nums[a]=nums[i];
                a++;
            }
        }
        return a;
    }
}