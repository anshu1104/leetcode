 class Solution {
    public int minDeletionSize(String[] strs) {

        int rows = strs.length;
        int cols = strs[0].length();
        int deleteCount = 0;

        // check each column
        for (int col = 0; col < cols; col++) {

            // check top to bottom in that column
            for (int row = 1; row < rows; row++) {

                if (strs[row].charAt(col) < strs[row - 1].charAt(col)) {
                    deleteCount++;
                    break; // column is bad, move to next column
                }
            }
        }
        return deleteCount;
    }
}
