class Solution {
        public List<String> watchedVideosByFriends(List<List<String>> w, int[][] f, int id, int level) {

                Queue<Integer> q = new LinkedList<>();
                        boolean[] vis = new boolean[f.length];

                                q.add(id);
                                        vis[id] = true;

                                                int l = 0;

                                                        while (l < level) {
                                                                    int sz = q.size();

                                                                                for (int i = 0; i < sz; i++) {
                                                                                                int x = q.poll();

                                                                                                                for (int y : f[x]) {
                                                                                                                                    if (!vis[y]) {
                                                                                                                                                            vis[y] = true;
                                                                                                                                                                                    q.add(y);
                                                                                                                                                                                                        }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                l++;
                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                HashMap<String, Integer> mp = new HashMap<>();

                                                                                                                                                                                                                                                                        for (int x : q) {
                                                                                                                                                                                                                                                                                    for (String s : w.get(x)) {
                                                                                                                                                                                                                                                                                                    mp.put(s, mp.getOrDefault(s, 0) + 1);
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                                                List<String> ans = new ArrayList<>(mp.keySet());

                                                                                                                                                                                                                                                                                                                                        Collections.sort(ans, (a, b) -> {
                                                                                                                                                                                                                                                                                                                                                    if (mp.get(a).equals(mp.get(b))) {
                                                                                                                                                                                                                                                                                                                                                                    return a.compareTo(b);
                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                            return mp.get(a) - mp.get(b);
                                                                                                                                                                                                                                                                                                                                                                                                    });

                                                                                                                                                                                                                                                                                                                                                                                                            return ans;
                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                }
