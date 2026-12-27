import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {

        // Step 1: Store frequency of every number
        HashMap<Integer, Integer> freq = new HashMap<>();
        int ones = 0;

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            if (num == 1) ones++;
        } 

        // Step 2: Handle 1 separately
        int ans = (ones % 2 == 0) ? ones - 1 : ones;

        // No need to process 1 again
        freq.remove(1);

        // Step 3: Try every number as the starting value
        for (int start : freq.keySet()) {

            int curr = start;
            int len = 0;

            while (freq.containsKey(curr)) {

                // Intermediate elements need at least 2 copies
                if (freq.get(curr) >= 2) {
                    len += 2;
                } else {
                    // Center element
                    len++;
                    break;
                }

                curr = curr * curr;
            }

            // Length should be odd
            if (len % 2 == 0) len--;
            ans = Math.max(ans, len);
        }

        return ans;
    }
}