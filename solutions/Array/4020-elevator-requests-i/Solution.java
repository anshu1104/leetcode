class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int a =0;
        int b =0;
        for(int floor : requests){
            a = a+ Math.abs(floor-b);
            b=floor;
        }
        return a;
    }
}