class Solution {
        public List<String> printVertically(String s) {
                String[] w = s.split(" ");

                        int mx = 0;

                                for (String x : w) {
                                            mx = Math.max(mx, x.length());
                                                    }

                                                            List<String> ans = new ArrayList<>();

                                                                    for (int i = 0; i < mx; i++) {
                                                                                StringBuilder sb = new StringBuilder();

                                                                                            for (String x : w) {
                                                                                                            if (i < x.length()) {
                                                                                                                                sb.append(x.charAt(i));
                                                                                                                                                } else {
                                                                                                                                                                    sb.append(' ');
                                                                                                                                                                                    }
                                                                                                                                                                                                }

                                                                                                                                                                                                            while (sb.length() > 0 && sb.charAt(sb.length()-1) == ' ') {
                                                                                                                                                                                                                            sb.deleteCharAt(sb.length()-1);
                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                    ans.add(sb.toString());
                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                    return ans;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        }
