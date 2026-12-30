class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;

        if (n < k) return arr[n];

        long[] F = new long[n + 1];
        for (int i = 0; i < k; i++) {
            F[i] = arr[i] % MOD;
        }

        long prod = 1;
        for (int i = 0; i < k; i++) {
            prod = prod * F[i] % MOD;
        }
        F[k] = prod;

        if (n == k) return (int) F[k];

        for (int j = k + 1; j <= n; j++) {
            long inv = modPow(F[j - k - 1], MOD - 2);
            F[j] = F[j - 1] * F[j - 1] % MOD * inv % MOD;
        }

        return (int) F[n];
    }

    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }
}
