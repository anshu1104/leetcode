 class Solution {
    public int[] plusOne(int[] digits) {

        // right se left traverse karo
        for (int i = digits.length - 1; i >= 0; i--) {

            // agar digit 9 se chhoti hai
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            // agar digit 9 hai
            digits[i] = 0;
        }

        // agar yaha aaye, matlab sab 9 the
        int[] result = new int[digits.length + 1];
        result[0] = 1;   // 999 + 1 = 1000
        return result;
    }
}
