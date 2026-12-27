class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder a = new StringBuilder();
        for(char c : s.toCharArray()){
            String b = Integer.toBinaryString(c);
            while(b.length()<8){
                b ="0"+b;
            }
            a.append(b);
        }
        String res = a.toString();
        int left =0;
        int right=res.length()-1;
        while(left<right){
            if(res.charAt(left)!=res.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
        
    }
}