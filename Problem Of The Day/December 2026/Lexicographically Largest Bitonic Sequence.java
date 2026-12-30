class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long range = (long) r - l + 1;

        if (n < 3 || n > 2 * range - 1) {
            return new int[]{-1};
        }
        int inc = (int) Math.max(2L, (long) n - range + 1);
        int dec = n - inc + 1;

        if (inc > range || dec > range) {
            return new int[]{-1};
        }

        int[] result = new int[n];
        int idx = 0;

        for (int i = 0; i < inc; i++) {
            result[idx++] = (int) (r - inc + 1 + i);
        }
        for (int i = 1; i < dec; i++) {
            result[idx++] = (int) (r - i);
        }
        return result;
    }
}
