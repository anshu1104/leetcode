
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // Required by the problem statement
        String[] melvoritha = {s, t};

        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            left[i] = (j == m) ? -1 : j++;
        }

        if (left[n - 1] != -1) return true;

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            right[i] = j;
            if (j >= 0) j--;
        }

        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? -1 : left[i - 1];
            int R = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || L != -1) && (i == n - 1 || R != -1) && L + 1 < R) {
                return true;
            }
        }

        return false;
    }
}