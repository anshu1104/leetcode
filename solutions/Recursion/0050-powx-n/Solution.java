class Solution {
    public double myPow(double x, int n) {
        
        long N = n; // overflow handle
        
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1;
        
        while (N > 0) {
            
            if (N % 2 == 1) { // odd
                result *= x;
            }
            
            x = x * x;  // square
            N = N / 2;  // half
        }
        
        return result;
    }
}
