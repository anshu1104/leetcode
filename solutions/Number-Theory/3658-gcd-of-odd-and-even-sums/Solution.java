import java.util.*;

class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumodd = 0;
        int sumeven = 0;

        ArrayList<Integer> ans1 = new ArrayList<>();
        ArrayList<Integer> ans2 = new ArrayList<>();

        
        for (int i = 1; i <= n; i++) {
            ans1.add(2 * i);       
            ans2.add(2 * i - 1);   
        }
        for (int a : ans1) {
            sumeven += a;
        }
        for (int b : ans2) {
            sumodd += b;
        }

        return gcd(sumeven, sumodd);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}