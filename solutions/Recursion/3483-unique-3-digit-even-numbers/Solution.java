class Solution {
    public int totalNumbers(int[] digits) {
        Set<Integer> uniqueNumbers = new HashSet<>();

        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                for (int k = 0; k < digits.length; k++) {

                    // Same digit copy cannot be used twice
                    if (i == j || j == k || i == k)
                        continue;

                    // No leading zero
                    if (digits[i] == 0)
                        continue;

                    // Last digit must be even
                    if (digits[k] % 2 != 0)
                        continue;

                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];

                    uniqueNumbers.add(num);
                }
            }
        }

        return uniqueNumbers.size();
    }
}
