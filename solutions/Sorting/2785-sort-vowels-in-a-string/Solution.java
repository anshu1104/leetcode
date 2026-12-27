class Solution {
    public String sortVowels(String s) {
          String vowels = "aeiouAEIOU";
        
        // Step 1: Collect vowels
        StringBuilder vowelList = new StringBuilder();
        for (char c : s.toCharArray()) { //take for-each loop
            if (vowels.indexOf(c) != -1) {
                vowelList.append(c);
            }
        }
        
        // Step 2: Sort vowels
        char[] arr = vowelList.toString().toCharArray();
        java.util.Arrays.sort(arr);
        
        // Step 3: Rebuild the string
        StringBuilder result = new StringBuilder();
        int vIndex = 0;
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                result.append(arr[vIndex++]);  // place sorted vowel
            } else {
                result.append(c);  // keep consonant
            }
        }
        
        return result.toString();
    }
}