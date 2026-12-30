class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int maxLen = 0;
        long sum = 0;
        Deque<Integer> maxDeque = new ArrayDeque<>();

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (!maxDeque.isEmpty() && arr[maxDeque.peekLast()] <= arr[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            int windowMax = arr[maxDeque.peekFirst()];
            int windowLen = right - left + 1;
            long cost = (long) windowLen * windowMax - sum;

            while (cost > k) {
                sum -= arr[left];
                if (maxDeque.peekFirst() == left) {
                    maxDeque.pollFirst();
                }
                left++;
                windowLen = right - left + 1;
                if (windowLen == 0) {
                    cost = 0;
                } else {
                    windowMax = arr[maxDeque.peekFirst()];
                    cost = (long) windowLen * windowMax - sum;
                }
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
