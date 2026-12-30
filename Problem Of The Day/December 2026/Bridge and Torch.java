import java.util.*;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        if (n == 1) return times[0];

        Arrays.sort(times);

        int total = 0;
        while (n > 3) {
            int cost1 = 2 * times[1] + times[0] + times[n - 1];
            int cost2 = 2 * times[0] + times[n - 2] + times[n - 1];

            total += Math.min(cost1, cost2);
            n -= 2;
        }

        if (n == 3) {
            total += times[0] + times[1] + times[2];
        } else if (n == 2) {
            total += times[1];
        } else if (n == 1) {
            total += times[0];
        }
        return total;
    }
}
