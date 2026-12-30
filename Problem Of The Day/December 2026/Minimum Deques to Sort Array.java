import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> rankOf = new HashMap<>();
        for (int i = 0; i < n; i++) {
            rankOf.put(sorted[i], i);
        }

        List<Integer> loList = new ArrayList<>();
        List<Integer> hiList = new ArrayList<>();
        Map<Integer, Integer> hiToDeque = new HashMap<>();
        Map<Integer, Integer> loToDeque = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int r = rankOf.get(arr[i]);

            Integer rightDeque = hiToDeque.get(r - 1);
            Integer leftDeque  = loToDeque.get(r + 1);

            if (rightDeque != null) {
                int d = rightDeque;
                hiToDeque.remove(r - 1);
                hiToDeque.put(r, d);
                hiList.set(d, r);
            } else if (leftDeque != null) {
                int d = leftDeque;
                loToDeque.remove(r + 1);
                loToDeque.put(r, d);
                loList.set(d, r);
            } else {
                int d = loList.size();
                loList.add(r);
                hiList.add(r);
                loToDeque.put(r, d);
                hiToDeque.put(r, d);
            }
        }
        return loList.size();
    }
}
