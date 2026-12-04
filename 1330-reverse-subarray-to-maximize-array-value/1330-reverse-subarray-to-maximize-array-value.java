class Solution {
        public int maxValueAfterReverse(int[] nums) {
                int n = nums.length;
                        int sum = 0;
                                int mn = Integer.MAX_VALUE;
                                        int mx = Integer.MIN_VALUE;

                                                for (int i = 0; i < n - 1; i++) {
                                                            int a = nums[i];
                                                                        int b = nums[i + 1];

                                                                                    sum += Math.abs(a - b);

                                                                                                mn = Math.min(mn, Math.max(a, b));
                                                                                                            mx = Math.max(mx, Math.min(a, b));
                                                                                                                    }

                                                                                                                            int gain = (mx - mn) * 2;

                                                                                                                                    for (int i = 0; i < n - 1; i++) {
                                                                                                                                                int d = Math.abs(nums[i] - nums[i + 1]);

                                                                                                                                                            int x = Math.abs(nums[0] - nums[i + 1]) - d;
                                                                                                                                                                        int y = Math.abs(nums[n - 1] - nums[i]) - d;

                                                                                                                                                                                    gain = Math.max(gain, Math.max(x, y));
                                                                                                                                                                                            }

                                                                                                                                                                                                    return sum + gain;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        }
