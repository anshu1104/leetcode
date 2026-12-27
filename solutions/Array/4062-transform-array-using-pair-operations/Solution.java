class Solution {
    public boolean canTransform(int[] source, int[] target) {
        if(source.length != target.length){
            return false;
        }
       int n = source.length;
    if(n==1) return source[0]==target[0];
        long sumSource =0;
        long sumTarget = 0;
        for(int i=0;i<n;i++){
            sumSource += source[i];
            sumTarget += target[i];
        }
        return sumSource == sumTarget;
    }
}