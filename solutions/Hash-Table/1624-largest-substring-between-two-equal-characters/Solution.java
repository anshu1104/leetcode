class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int a = s.length();
        int maxLen =-1;
        for(int i=0;i<a;i++){
            for(int j=a-1;j>=0;j--){
                if(s.charAt(i)==s.charAt(j)){
                    maxLen = Math.max(maxLen, j - i - 1);
                    break;

                }
            }
        }
      return maxLen;
    }
}