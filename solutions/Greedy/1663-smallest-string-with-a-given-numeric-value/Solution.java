class Solution {
    public String getSmallestString(int n, int k) {
        char arr[] = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = 'a';
        }
        int g = k - n;
        for (int i = n - 1; i >= 0; i--) {

            int value = Math.min(g, 25);

            int num = value + 1;

            char ch = (char)('a' + num - 1);

            arr[i] = ch;

            g = g - value;
        }
        return new String(arr);
    }
}