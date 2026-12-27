class Solution {
    public boolean doesAliceWin(String s) {
        // vowels ka set banalo
        String vowels = "aeiou";
        
        // har character check karo ki vowel hai ya nahi
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                // agar ek bhi vowel mila toh Alice jeetegi
                return true;
            }
        }
        
        // agar ek bhi vowel nahi mila toh Alice nahi jeetegi
        return false;
    }
}