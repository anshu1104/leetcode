class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < landStartTime.length; i++) {
            for (int j = 0; j < waterStartTime.length; j++) {

                // Land -> Water
                int landfinish = landStartTime[i] + landDuration[i];

                int waterstart = Math.max(landfinish, waterStartTime[j]);

                int finish1 = waterstart + waterDuration[j];

                // Water -> Land
                int waterfinish = waterStartTime[j] + waterDuration[j];

                int landstart = Math.max(waterfinish, landStartTime[i]);

                int finish2 = landstart + landDuration[i];

                ans = Math.min(ans, Math.min(finish1, finish2));
            }
        }

        return ans;
        
    }
}