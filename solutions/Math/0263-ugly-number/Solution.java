class Solution {

    public boolean isUgly(int n) {

        if (n <= 0) return false;

        // divide by 2
        while (n % 2 == 0) {
            n /= 2;
        }

        // divide by 3
        while (n % 3 == 0) {
            n /= 3;
        }

        // divide by 5
        while (n % 5 == 0) {
            n /= 5;
        }

        return n == 1;
    }
}