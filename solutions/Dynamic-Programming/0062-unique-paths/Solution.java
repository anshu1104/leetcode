// with recursion--tle
// class Solution {
//     public int uniquePaths(int m, int n) {
//        if(m==1 && n==1) return 1;
//        if(m==0 || n==0) return 0;
//        int rightway =  uniquePaths(m,n-1);
//        int downway = uniquePaths(m-1,n);
//        return rightway + downway;
//     }
// }

// with dp
class Solution {
      static int Paths( int m,int n,int [][]dp) {
        if(m==1 && n==1) return 1;
        if(m==0 || n==0) return 0;
        if (dp[m][n]!=-1) return dp[m][n];
        int rightway =  Paths(m,n-1,dp);
        int downway = Paths(m-1,n,dp);
        return dp[m][n] = rightway + downway;
      }

    public int uniquePaths(int m, int n) {
        int [][] dp = new int [m+1][n+1];
        for (int i = 0;i<=m;i++){
            for (int j =0;j<=n;j++){
                dp[i][j]= -1;
            }
        }
        return Paths(m,n,dp);
    }
}  