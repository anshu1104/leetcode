class Solution {

    private int solve(int[] start1, int[] duration1,int[] start2, int[] duration2) {

        int minFinish = Integer.MAX_VALUE;

        // First category ki sabse jaldi finish hone wali ride
        for (int i = 0; i < start1.length; i++) {
            minFinish = Math.min(minFinish,start1[i] + duration1[i]);
        }

        int ans = Integer.MAX_VALUE;

        // Second category ki har ride try karo
        for (int i = 0; i < start2.length; i++) {

            int finishTime =Math.max(minFinish, start2[i]) + duration2[i];

            ans = Math.min(ans, finishTime);
        }

        return ans;
    }

    public int earliestFinishTime(int[] landStartTime,int[] landDuration,int[] waterStartTime,
                                  int[] waterDuration)
    {

        return Math.min(solve(landStartTime, landDuration,waterStartTime, waterDuration),
                         solve(waterStartTime, waterDuration,landStartTime, landDuration) ); 
                    
    }
}