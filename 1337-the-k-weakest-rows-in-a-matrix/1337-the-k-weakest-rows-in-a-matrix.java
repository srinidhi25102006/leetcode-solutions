class Solution {
        public int[] kWeakestRows(int[][] mat, int k) {
                int m = mat.length;
                        int[][] a = new int[m][2];

                                for (int i = 0; i < m; i++) {
                                            int c = 0;

                                                        for (int j = 0; j < mat[i].length; j++) {
                                                                        if (mat[i][j] == 1) {
                                                                                            c++;
                                                                                                            }
                                                                                                                        }

                                                                                                                                    a[i][0] = i;
                                                                                                                                                a[i][1] = c;
                                                                                                                                                        }

                                                                                                                                                                Arrays.sort(a, (x, y) -> {
                                                                                                                                                                            if (x[1] != y[1]) {
                                                                                                                                                                                            return x[1] - y[1];
                                                                                                                                                                                                        }
                                                                                                                                                                                                                    return x[0] - y[0];
                                                                                                                                                                                                                            });

                                                                                                                                                                                                                                    int[] ans = new int[k];

                                                                                                                                                                                                                                            for (int i = 0; i < k; i++) {
                                                                                                                                                                                                                                                        ans[i] = a[i][0];
                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                        return ans;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            }
