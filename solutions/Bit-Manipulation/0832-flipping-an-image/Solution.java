class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
         int n = image.length;

        for (int[] row : image) {
            int left = 0, right = n - 1;

            while (left <= right) {
                // Swap + invert at the same time
                int temp = row[left] ^ 1;   // invert using XOR (0→1, 1→0)
                row[left] = row[right] ^ 1;
                row[right] = temp;

                left++;
                right--;
            }
        }
        return image;
    }
}