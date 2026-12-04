class Solution {
        public int minSetSize(int[] arr) {
                HashMap<Integer, Integer> mp = new HashMap<>();

                        for (int x : arr) {
                                    mp.put(x, mp.getOrDefault(x, 0) + 1);
                                            }

                                                    ArrayList<Integer> a = new ArrayList<>(mp.values());

                                                            Collections.sort(a, Collections.reverseOrder());

                                                                    int sum = 0;
                                                                            int ans = 0;
                                                                                    int n = arr.length;

                                                                                            for (int x : a) {
                                                                                                        sum += x;
                                                                                                                    ans++;

                                                                                                                                if (sum >= n / 2) {
                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                                    }

                                                                                                                                                                            return ans;
                                                                                                                                                                                }
                                                                                                                                                                                }
