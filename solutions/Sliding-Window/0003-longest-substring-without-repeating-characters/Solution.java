class Solution {
    public int lengthOfLongestSubstring(String s) {
         HashSet<Character> set = new HashSet<>();
        int left = 0;       // start pointer of the window
        int maxLen = 0;     // to store the maximum length found

        // Move the right pointer one step at a time
        for (int right = 0; right < s.length(); right++) {
            // If duplicate character is found, move left pointer until it's gone
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add the current character to the set
            set.add(s.charAt(right));

            // Update maximum window size
            maxLen = Math.max(maxLen, right - left + 1);
        }

        // Return the result
        return maxLen;
    }
}