class Solution {
    public char processStr(String s, long k) {
        int n = s.length();
        long[] lengths = new long[n]; // Step 1 ke liye
        long len = 0;

        // STEP 1: Forward Pass - Sirf length calculate karo
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                len++;
            } else if (ch == '*') {
                if (len > 0) len--; // Backspace
            } else if (ch == '#') {
                len = len * 2;      // Double ho gaya
            }
            // '%' length ko change nahi karta to ise aise hi chor do
            
            lengths[i] = len;
        }

        // Agar k hamari total length se hi bahar hai
        if (k < 0 || k >= lengths[n - 1]) return '.';

        // STEP 2: Backward Pass - Time Travel karke k ka picha karo
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            
            // ch add hone se pehle length kya thi?
            long prevLen = (i > 0) ? lengths[i - 1] : 0; 

            if (ch == '%') {
                // Reverse ka mirror formula
                k = lengths[i] - 1 - k;
                
            } else if (ch == '#') {
                // Agar k dusre half (copied half) mein hai, 
                // toh use first half mein le aao
                if (k >= prevLen) {
                    k = k - prevLen;
                }
                
            } else if (ch == '*') {
                // Backspace se humare k ko koi farq nahi padta
                continue;
                
            } else if (Character.isLetter(ch)) {
                // Agar hum theek ushi position pe khade hain jahan ye letter append hua tha
                if (k == prevLen) {
                    return ch; // Yahi humara answer hai!
                }
            }
        }

        return '.';
    }
}