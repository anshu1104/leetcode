class Solution {
    public double angleClock(int hour, int minutes) {
        double hrs = (hour % 12) * 30 + minutes * 0.5  ;
        double min = minutes * 6;
        double angle = Math.abs(hrs - min);
        return Math.min(angle, 360 - angle);
    }
}