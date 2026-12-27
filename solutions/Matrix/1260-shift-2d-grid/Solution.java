// class Solution {
//     public List<List<Integer>> shiftGrid(int[][] grid, int k) {
//         int a = grid.length;
//         int b = grid[0].length;
//         int c = a * b;
//         k = k % c;
//         List<List<Integer>> ans = new ArrayList<>();
//         int[][] newGrid = new int[a][b];

//         for (int i = 0; i < a; i++) {
//             for (int j = 0; j < b; j++) {
//                 int idx = (i * b + j + k) % (a * b);
//                 int row = idx / b;
//                 int col = idx % b;
//                 newGrid[row][col] = grid[i][j];
//             }
//         }
//         for (int i = 0; i < a; i++) {
//             List<Integer> row = new ArrayList<>();
//             for (int j = 0; j < b; j++) {
//                 row.add(newGrid[i][j]);
//             }
//             ans.add(row);
//         }

//         return ans;
//     }
// }
class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int row = grid.length;
        int col = grid[0].length;
        int n = row * col;

        k = k % n;

        if (k != 0) {
            reverse(grid, col, 0, n - 1);
            reverse(grid, col, 0, k - 1);
            reverse(grid, col, k, n - 1);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int[] r : grid) {
            List<Integer> rowList = new ArrayList<>();
            for (int val : r) {
                rowList.add(val);
            }
            result.add(rowList);
        }
        return result;
    }

    private void reverse(int[][] grid, int col, int i, int j) {
        while (i < j) {
            int temp = grid[i / col][i % col];
            grid[i / col][i % col] = grid[j / col][j % col];
            grid[j / col][j % col] = temp;
            i++;
            j--;
        }
    }
}