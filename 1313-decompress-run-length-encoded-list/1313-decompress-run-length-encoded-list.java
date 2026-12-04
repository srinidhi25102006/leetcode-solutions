class Solution {
        public int[] decompressRLElist(int[] nums) {
                ArrayList<Integer> a = new ArrayList<>();

                        for (int i = 0; i < nums.length; i += 2) {
                                    int f = nums[i];
                                                int v = nums[i + 1];

                                                            for (int j = 0; j < f; j++) {
                                                                            a.add(v);
                                                                                        }
                                                                                                }

                                                                                                        int[] ans = new int[a.size()];

                                                                                                                for (int i = 0; i < a.size(); i++) {
                                                                                                                            ans[i] = a.get(i);
                                                                                                                                    }

                                                                                                                                            return ans;
                                                                                                                                                }
                                                                                                                                                }
