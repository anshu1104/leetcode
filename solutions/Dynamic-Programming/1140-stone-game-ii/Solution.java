class Solution {
    int dp[][][]=new int[2][101][101];
    int solve(int person,int i,int M ,int piles[],int n)
    {
        if(i>=n)
        return 0;
        if(dp[person][i][M]!=-1)
        return dp[person][i][M];
        int stones=0;
        int result=person==0?-1:Integer.MAX_VALUE;
        for(int x=1;x<=Math.min(n-i,2*M);x++)
        {
            stones+=piles[i+x-1];
            if(person==0)
            result=Math.max(result,stones+solve(1,i+x,Math.max(M,x),piles,n));
            else
            result=Math.min(result,solve(0,i+x,Math.max(M,x),piles,n));
        }
        return dp[person][i][M]=result;
    }
    public int stoneGameII(int[] piles) {
        int n=piles.length;
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<101;j++)
            {
                
                    Arrays.fill(dp[i][j],-1);
                }
        }
        int ans=solve(0,0,1,piles,n);
        return ans;


    }
}