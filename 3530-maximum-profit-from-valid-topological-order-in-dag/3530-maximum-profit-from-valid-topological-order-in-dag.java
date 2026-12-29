class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}