// Last updated: 12/7/2026, 4:49:05 PM
1class Solution {
2    public int lengthOfLIS(int[] nums) {
3        // dp[i] = max(dp[i], dp[j]+1);
4        // dp[3] = max(1, 2);
5        // 3>2
6        // dp[4] = 
7        int n = nums.length;
8        int[] dp = new int[n];
9        Arrays.fill(dp, 1);
10        int maxLength = 1;
11
12        for (int i=1; i<n; i++) {
13            for (int j=0; j<i; j++) {
14                if (nums[i] > nums[j]) {
15                    dp[i] = Math.max(dp[i], dp[j]+1);
16                }
17            } 
18            maxLength = Math.max(maxLength, dp[i]);
19        }
20        return maxLength;
21    }
22
23}