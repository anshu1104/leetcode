class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if(matrix.length == 0)
            return new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
       ArrayList<Integer> ans = new ArrayList<>();
        int top   = 0;
        int down  = m-1;
        int left  = 0;
        int right = n-1;
        int dir = 0;
        /* dir=0
        //0   -> left  to right
        //1   -> top   to down
        //2   -> right to left
        //3   -> down  to top
        */
        while(top <= down && left <= right) {
            //left to right
            if(dir == 0) {
                for(int i = left; i<=right; i++) {
                   ans.add(matrix[top][i]);
                }
                top++;
            }
            
            //top to down
            if(dir == 1) {
                for(int i = top; i<=down; i++) {
                    ans.add(matrix[i][right]);
                }
                right--;
            }
            
            //right to left
            if(dir == 2) {
                for(int i = right; i>=left; i--) {
                   ans.add(matrix[down][i]);
                }
                down--;
            }
            
            //down to top
            if(dir == 3) {
                for(int i = down; i>=top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
            
            dir = (dir+1)%4;
        }
        return ans;
    }
}