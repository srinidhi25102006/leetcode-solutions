class Solution {
        public int[] arrayRankTransform(int[] arr) {
                int[] a = arr.clone();

                        Arrays.sort(a);

                                HashMap<Integer, Integer> mp = new HashMap<>();

                                        int r = 1;

                                                for (int x : a) {
                                                            if (!mp.containsKey(x)) {
                                                                            mp.put(x, r);
                                                                                            r++;
                                                                                                        }
                                                                                                                }

                                                                                                                        for (int i = 0; i < arr.length; i++) {
                                                                                                                                    arr[i] = mp.get(arr[i]);
                                                                                                                                            }

                                                                                                                                                    return arr;
                                                                                                                                                        }
                                                                                                                                                        }
