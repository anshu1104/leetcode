class Solution {
    boolean found=false;
    public boolean isPowerOfFour(int n) {
        rec(n);
        return found;
        
    }
    void rec(int n){
        if(n==1){
            found = true;
            return;
        }
        if(n<=0||n%4!=0){
            return;
        }
        rec(n/4);
    }
}