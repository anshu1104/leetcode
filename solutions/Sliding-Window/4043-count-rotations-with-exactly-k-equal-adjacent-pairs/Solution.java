class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();
        int ans=0;
        String doubled = s + s;
        for(int i =0;i<n;i++){
            int scop=0;
            for(int j=i;j<i+n-1;j++){
                if(doubled.charAt(j)==doubled.charAt(j+1)) scop++;
            }
            if (scop==k) ans++;
        }
        return ans;
    }
}