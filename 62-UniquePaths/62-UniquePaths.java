// Last updated: 12/3/2026, 5:48:35 PM
1class Solution {
2    public int uniquePaths(int m, int n) {
3        int[][] dp = new int[m][n];
4
5        for (int j=0; j<n; j++) {
6            dp[0][j] = 1;
7        }
8        for (int i=0; i<m; i++) {
9            dp[i][0] = 1;
10        }
11        for (int i=1; i<m; i++) {
12            for (int j=1; j<n; j++) {
13                dp[i][j] = dp[i-1][j] + dp[i][j-1];
14            }
15        }
16        return dp[m-1][n-1];
17    }
18}