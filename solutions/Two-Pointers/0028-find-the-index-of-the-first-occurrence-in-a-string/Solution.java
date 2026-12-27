class Solution {
    public static int strStr(String haystack, String needle) {

        // If needle is empty
        if (needle.length() == 0) {
            return 0;
        }

        // Loop through haystack
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            int j = 0;

            // Check character by character
            while (j < needle.length() &&
                   haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            // If full needle matched
            if (j == needle.length()) {
                return i;
            }
        }

        // If needle not found
        return -1;
    }

    // For testing
    public static void main(String[] args) {
        System.out.println(strStr("hellohello", "llo")); // 2
        System.out.println(strStr("computer", "putt"));  // -1
    }
}
