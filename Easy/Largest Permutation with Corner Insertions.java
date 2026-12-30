import java.util.*;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        int n = arr.length;
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int val = arr[i];
            if (deque.isEmpty() || val >= deque.peekFirst()) {
                deque.addFirst(val);
            } else {
                deque.addLast(val);
            }
        }
        return new ArrayList<>(deque);
    }
}
