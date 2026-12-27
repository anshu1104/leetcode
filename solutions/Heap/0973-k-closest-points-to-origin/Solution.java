class Solution {
    public int[][] kClosest(int[][] points, int k) {

        ArrayList<double[]> result = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];
            double distance = Math.sqrt(x * x + y * y);
            result.add(new double[]{distance, i});
        }
        Collections.sort(result, (a, b) -> Double.compare(a[0], b[0]));
        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            int index = (int) result.get(i)[1];
            ans[i] = points[index];
        }

        return ans;
    }
}