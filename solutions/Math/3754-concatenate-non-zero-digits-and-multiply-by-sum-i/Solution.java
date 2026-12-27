class Solution {
    public long sumAndMultiply(int n) {

        long sum = 0;
        long ans = 0;
        long place = 1;

        while (n > 0) {
            long digit = n % 10;

            if (digit != 0) {
                ans = digit * place + ans;
                place *= 10;
            }

            n /= 10;
        }

        long temp = ans;  

        while (temp != 0) {
            long digit = temp % 10;
            sum += digit;
            temp /= 10;
        }

        return ans * sum;
    }
}