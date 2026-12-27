// class Solution {
//     public int longestCommonSubsequence(String text1, String text2) {
       
//        return lcs(text1,text2, 0,0);
       
//     }

//     public int lcs(String text1, String text2,int i , int j){
//         if(i==text1.length()|| j==text2.length()) return 0;
//         if (text1.charAt(i) == text2.charAt(j))
//         return 1 + lcs(text1, text2, i + 1, j + 1);
//         else{
//             int skipText1 = lcs(text1, text2, i + 1, j);
//             int skipText2 = lcs(text1, text2, i, j + 1);
//             return Math.max(skipText1, skipText2);
//         }
//     }
// }



class Solution {

    public int longestCommonSubsequence(String text1, String text2) {

        int[][] dp = new int[text1.length()][text2.length()];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return lcs(text1, text2, 0, 0, dp);
    }

    private int lcs(String text1, String text2, int i, int j, int[][] dp) {

        // Base Case
        if (i == text1.length() || j == text2.length()) {
            return 0;
        }

        // Already computed
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Characters match
        if (text1.charAt(i) == text2.charAt(j)) {
            dp[i][j] = 1 + lcs(text1, text2, i + 1, j + 1, dp);
        } else {
            int skipText1 = lcs(text1, text2, i + 1, j, dp);
            int skipText2 = lcs(text1, text2, i, j + 1, dp);

            dp[i][j] = Math.max(skipText1, skipText2);
        }

        return dp[i][j];
    }
}
