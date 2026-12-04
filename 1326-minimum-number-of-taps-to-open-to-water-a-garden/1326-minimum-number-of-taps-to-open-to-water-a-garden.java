class Solution {
        public int minTaps(int n, int[] ranges) {
                int[] a = new int[n + 1];

                        for (int i = 0; i <= n; i++) {
                                    int l = Math.max(0, i - ranges[i]);
                                                int r = Math.min(n, i + ranges[i]);

                                                            a[l] = Math.max(a[l], r);
                                                                    }

                                                                            int ans = 0;
                                                                                    int end = 0;
                                                                                            int mx = 0;

                                                                                                    for (int i = 0; i < n; i++) {
                                                                                                                mx = Math.max(mx, a[i]);

                                                                                                                            if (i == end) {
                                                                                                                                            if (mx <= i) {
                                                                                                                                                                return -1;
                                                                                                                                                                                }

                                                                                                                                                                                                ans++;
                                                                                                                                                                                                                end = mx;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                            return ans;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                }
