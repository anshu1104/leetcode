class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int n : nums1) set1.add(n);
        for(int n : nums2) set2.add(n);

        set1.retainAll(set2); // intersection

        int[] ans = new int[set1.size()];
        int i = 0;
        for(int n : set1){
            ans[i] = n; // ans[i++] = n iska matlab  i = i+1 
            i=i+1;
        }
        return ans; 
    }
}