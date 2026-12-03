// Last updated: 12/3/2026, 6:10:37 PM
1class Solution {
2    public int uniquePathsWithObstacles(int[][] grid) {
3        int m = grid.length;
4        int n = grid[0].length;
5
6        int[][] dp = new int[m][n];
7        if (grid[0][0] == 1) return 0;
8
9        dp[0][0] = 1;
10        for (int i=0; i<m; i++) {
11            for (int j=0; j<n; j++) {
12                if (grid[i][j] == 1) {
13                    dp[i][j] = 0;
14                    continue;
15                }
16                if (i == 0 && j == 0) {
17                    continue;
18                }
19                int up = 0;
20                int left = 0;
21                if (i>0) {
22                    up = dp[i-1][j];
23                }
24                if (j>0) {
25                    left = dp[i][j-1];
26                }
27                dp[i][j] = up+left;
28
29            }
30        }
31        return dp[m-1][n-1];
32    }
33}