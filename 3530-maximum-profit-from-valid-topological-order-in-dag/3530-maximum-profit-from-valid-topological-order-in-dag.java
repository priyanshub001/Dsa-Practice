class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int total = 1 << n;

        long[] dp = new long[total];

        java.util.Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((prereq[i] & mask) != prereq[i]) {
                    continue;
                }

                int newMask = mask | bit;

                long profit = dp[mask] + (long) score[i] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[total - 1];
    }
}