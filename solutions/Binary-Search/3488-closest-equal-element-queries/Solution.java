import java.util.*;

class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        
        // Step 1: map value -> indices
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        
        List<Integer> result = new ArrayList<>();
        
        // Step 2: process queries
        for (int q : queries) {
            int val = nums[q];
            List<Integer> list = map.get(val);
            
            if (list.size() == 1) {
                result.add(-1);
                continue;
            }
            
            // binary search to find position
            int pos = Collections.binarySearch(list, q);
            
            int size = list.size();
            
            // left neighbor
            int leftIdx = list.get((pos - 1 + size) % size);
            
            // right neighbor
            int rightIdx = list.get((pos + 1) % size);
            
            // compute circular distances
            int d1 = Math.abs(q - leftIdx);
            d1 = Math.min(d1, n - d1);
            
            int d2 = Math.abs(q - rightIdx);
            d2 = Math.min(d2, n - d2);
            
            result.add(Math.min(d1, d2));
        }
        
        return result;
    }
}