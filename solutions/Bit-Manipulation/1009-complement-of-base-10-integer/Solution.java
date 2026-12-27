class Solution {
    public int bitwiseComplement(int n) {

        if (n == 0) return 1;   // special case

        int mask = 0;
        int temp = n;

        // Create mask with all 1s
        while (temp > 0) {
            mask = (mask << 1) | 1;  //This builds 111...
            temp = temp >> 1; //This removes the last bit.
        }

        return n ^ mask;
    }
}