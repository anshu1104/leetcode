class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> res = new ArrayList<>();
        int n = num.length;
        
        for (int i = n - 1; i >= 0; i--) {
            int sum = num[i] + k % 10;  // add current digit of k
            k /= 10;                    // remove last digit of k
            
            sum += 0;                    // optional if carry needed later
            res.add(sum % 10);           // current digit
            k += sum / 10;               // carry added to k
        }
        
        // process remaining k
        while (k > 0) {
            res.add(k % 10);
            k /= 10;
        }
        
        // reverse to get correct order
        Collections.reverse(res);
        return res;
    }
}