class Solution {
        public int minDifficulty(int[] a, int d) {
                int n = a.length;

                        if (n < d) {
                                    return -1;
                                            }

                                                    int[][] dp = new int[d + 1][n + 1];

                                                            for (int[] x : dp) {
                                                                        Arrays.fill(x, 1000000000);
                                                                                }

                                                                                        dp[0][0] = 0;

                                                                                                for (int i = 1; i <= d; i++) {
                                                                                                            for (int j = i; j <= n; j++) {
                                                                                                                            int mx = 0;

                                                                                                                                            for (int k = j; k >= i; k--) {
                                                                                                                                                                mx = Math.max(mx, a[k - 1]);

                                                                                                                                                                                    dp[i][j] = Math.min(dp[i][j],
                                                                                                                                                                                                                dp[i - 1][k - 1] + mx);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                            return dp[d][n];
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                }
