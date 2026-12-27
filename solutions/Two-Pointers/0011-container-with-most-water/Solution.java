class Solution {
    public int maxArea(int[] height) {
        int a = height.length;
        int max =0;
        int cur=0;
        int left =0;
        int right = a-1;
        while(left<right){
               int width = right - left;
                int h = Math.min(height[left], height[right]);
                cur = width * h;
                max= Math.max(cur,max);
                if(height[left] < height[right]){
                    left++;
                }else{right--;}
        }
        
        return max;
    }
}
 // for(int i = 0;i<a;i++){
        //     for(int j = a-1;j>=0;j--){
        //         int width = j - i;
        //         int h = Math.min(height[i], height[j]);
        //         cur = width * h;
        //         max= Math.max(cur,max);
        //     }
        // }