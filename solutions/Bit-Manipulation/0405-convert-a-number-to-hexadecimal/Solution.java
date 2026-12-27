class Solution {
    public String toHex(int num) {
        
        if (num == 0) return "0";
        
        char[] hex = {
            '0','1','2','3','4','5','6','7',
            '8','9','a','b','c','d','e','f'
        };
        
        StringBuilder result = new StringBuilder();
        
        while (num != 0) {
            int digit = num & 15;      // last 4 bits
            result.append(hex[digit]); // map to hex
            num >>>= 4;                // unsigned shift
        }
        
        return result.reverse().toString();
    }
}