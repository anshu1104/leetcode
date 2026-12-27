class Solution {
    public int hammingWeight(int n) {
        int s = no(n).length();
        String str =no(n);
        int count=0;
        for(int i=0;i<s;i++){
            if(str.charAt(i)=='1'){
                count++;
            }
        }
        return count;
        
    }
    public static String no(int n){
        StringBuilder sb= new StringBuilder();
        while(n>0){
            int rem = n%2;
            sb.append(rem);
            n=n/2;
        }
        return sb.reverse().toString();
    }
}