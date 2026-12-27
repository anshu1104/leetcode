class Solution {
    public boolean uniformArray(int[] nums1) {
        if (nums1 == null || nums1.length <= 1) {
            return true;
        }

        int countOdd = 0;
        int countEven = 0;

        for (int x : nums1) {
            if ((x & 1) != 0) {
                countOdd++;
            } else {
                countEven++;
            }
        }

        // If all elements already have the same parity:
        if (countOdd == 0 || countEven == 0) {
            return true;
        }

        // If at least one odd number exists, we can always alter parities:
        return countOdd > 0;
    }
}