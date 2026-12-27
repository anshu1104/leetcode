class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans=0;
        for(int i=0;i<word.length();i++){
            for(int j=0;j<chars.length();j++){
                if(word.charAt(i)==chars.charAt(j) && limits[j]>0){
                    ans++;
                    limits[j]--;
                    break;
                }
            }
        }
        return ans;
    }
}