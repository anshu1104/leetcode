class Solution {
    public boolean canWinNim(int n) {
        if(n==1||n==2||n==3) {
            return true;
        }
        boolean taken = true;
        if(n%4==0){
            taken = false;
        }
        if(taken) {
            return true;
        }else return false;

      
        
    }
}