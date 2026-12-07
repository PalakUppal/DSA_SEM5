// Last updated: 12/7/2026, 5:16:37 PM
1class Solution {
2    public int coinChange(int[] coins, int amount) {
3        // dp[0] = 0 amount ka lia kitna mini coins ki requirement hai
4        int[] dp = new int[amount+1];
5        Arrays.fill(dp, amount+1);
6        dp[0] = 0;
7
8        for (int i=1; i<=amount; i++) {
9            for (int coin : coins) {
10                if (coin <= i) {
11                    dp[i] = Math.min(dp[i], 1+dp[i-coin]);
12                }
13            }
14        }
15        if (dp[amount] == amount+1) {
16            return -1;
17        }
18        return dp[amount];
19    }
20}