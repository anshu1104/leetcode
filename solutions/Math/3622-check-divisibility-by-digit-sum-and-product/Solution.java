class Solution {
    public boolean checkDivisibility(int n) {
        int sum=0;
        int prod=1;
        int curr=n;
        
        while(curr>0){
            int digit= curr%10;
            prod= prod *digit;
            sum = sum+digit;
            curr=curr/10;
        }
        int result=sum+prod;
        if(n%result==0) 
        return true;
        else {
            return false;
        }
        
        
    }
}