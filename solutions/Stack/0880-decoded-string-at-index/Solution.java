class Solution {
    public String decodeAtIndex(String s, int k) {

        int n = s.length();
        long size = 0;
        long K = k;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                size = size * (ch - '0');
            } else {
                size++;
            }
        }

        for (int i = n - 1; i >= 0; i--) {

            char ch = s.charAt(i);
            K = K % size;

            if (K == 0 && Character.isLetter(ch)) {
                return String.valueOf(ch);
            }

            if (Character.isLetter(ch)) {
                size--;
            } else {
                size /= (ch - '0');
            }
        }
        return "";
    }
}