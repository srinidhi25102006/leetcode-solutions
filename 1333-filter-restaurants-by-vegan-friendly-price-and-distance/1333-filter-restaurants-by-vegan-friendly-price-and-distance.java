class Solution {
        public List<Integer> filterRestaurants(int[][] r, int v, int p, int d) {
                List<int[]> a = new ArrayList<>();

                        for (int[] x : r) {
                                    if ((v == 0 || x[2] == 1) && x[3] <= p && x[4] <= d) {
                                                    a.add(x);
                                                                }
                                                                        }

                                                                                Collections.sort(a, (x, y) -> {
                                                                                            if (x[1] != y[1]) {
                                                                                                            return y[1] - x[1];
                                                                                                                        }
                                                                                                                                    return y[0] - x[0];
                                                                                                                                            });

                                                                                                                                                    List<Integer> ans = new ArrayList<>();

                                                                                                                                                            for (int[] x : a) {
                                                                                                                                                                        ans.add(x[0]);
                                                                                                                                                                                }

                                                                                                                                                                                        return ans;
                                                                                                                                                                                            }
                                                                                                                                                                                            }
