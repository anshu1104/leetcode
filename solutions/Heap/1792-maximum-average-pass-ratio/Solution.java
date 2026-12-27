class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

        // Step 1: put all classes in heap
        for (int[] c : classes) {
            int pass = c[0], total = c[1];
            pq.offer(new double[]{getGain(pass, total), pass, total});
        }

        // Step 2: give extra students one by one
        while (extraStudents-- > 0) {
            double[] top = pq.poll(); // class with best gain
            int pass = (int) top[1];
            int total = (int) top[2];
            pass++;
            total++;
            pq.offer(new double[]{getGain(pass, total), pass, total});
        }

        // Step 3: calculate final average
        double sum = 0.0;
        while (!pq.isEmpty()) {
            double[] c = pq.poll();
            int pass = (int) c[1];
            int total = (int) c[2];
            sum += (double) pass / total;
        }

        return sum / classes.length;
    }

    // Gain formula
    private double getGain(int pass, int total) {
        return ((double)(pass + 1) / (total + 1)) - ((double) pass / total);
    }
}