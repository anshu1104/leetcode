class Solution {
    public int totalWaviness(int num1, int num2) {
         
        int total = 0;

        for (int num = num1; num <= num2; num++) {

            String s = String.valueOf(num);
            int waviness = 0;

            for (int i = 1; i < s.length() - 1; i++) {

                int a = s.charAt(i - 1) - '0';
                int b = s.charAt(i) - '0';
                int c = s.charAt(i + 1) - '0';

                if ((b > a && b > c) ||(b < a && b < c)) {
                    waviness++;
                }
            }

            total += waviness;
        }

        return total;
    }
}