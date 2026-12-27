class Solution {
    public boolean rotateString(String s, String goal) {
        int n = s.length();
        int t = goal.length();
        if(n!=t){
            return false;
        }

        String doubled = s + s;
        return doubled.contains(goal);
    }
}
 