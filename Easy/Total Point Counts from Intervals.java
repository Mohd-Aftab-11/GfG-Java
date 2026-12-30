class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        long[] diff = new long[n + 1];

        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            diff[r + 1] -= count;
        }
        int[] result = new int[n];
        long running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            result[i] = (int) running;
        }
        return result;
    }
}
