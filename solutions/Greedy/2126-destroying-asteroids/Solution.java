class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        long sum = mass;
        Arrays.sort(asteroids);
        for(int num:asteroids){
            if(sum<num){
                return false;
            }
            sum = sum + num;
        }
        return true;
    }
}