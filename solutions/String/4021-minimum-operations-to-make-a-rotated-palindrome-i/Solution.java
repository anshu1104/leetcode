class Solution {
    public int minOperations(String s) {
        int n = s.length();
        int min_total=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int curr=i;
            for(int j=0;j<n/2;j++){
                char c1 = s.charAt((j+i) % n);
                char c2 = s.charAt((n-1-j+i)%n);
                int diff1 = (c2-c1 +26)%26;
                int diff2= (c1-c2 +26)%26;
                curr = curr +Math.min(diff1,diff2);
            }
            min_total= Math.min(min_total,curr);
        }
        return min_total;
    }
}