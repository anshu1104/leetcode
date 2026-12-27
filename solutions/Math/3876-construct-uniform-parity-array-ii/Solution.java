class Solution {
    public boolean uniformArray(int[] nums1) {
        int smallestOdd = Integer.MAX_VALUE;
        boolean hasOdd = false;
        boolean hasEven = false;

        // Find the smallest odd number
        for (int num : nums1) {
            if ((num & 1) == 0) {
                hasEven = true;
            } else {
                hasOdd = true;
                smallestOdd = Math.min(smallestOdd, num);
            }
        }

        // All elements have the same parity
        if (!hasOdd || !hasEven) {
            return true;
        }

        // Mixed parity:
        // Every even number must have a smaller odd number.
        for (int num : nums1) {
            if ((num & 1) == 0 && num <= smallestOdd) {
                return false;
            }
        }

        return true;
    }
}