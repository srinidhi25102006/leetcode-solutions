class Solution {
        public int[][] diagonalSort(int[][] mat) {
                int m = mat.length;
                        int n = mat[0].length;

                                for (int j = 0; j < n; j++) {
                                            sort(mat, 0, j);
                                                    }

                                                            for (int i = 1; i < m; i++) {
                                                                        sort(mat, i, 0);
                                                                                }

                                                                                        return mat;
                                                                                            }

                                                                                                public void sort(int[][] mat, int r, int c) {
                                                                                                        ArrayList<Integer> a = new ArrayList<>();

                                                                                                                int i = r, j = c;

                                                                                                                        while (i < mat.length && j < mat[0].length) {
                                                                                                                                    a.add(mat[i][j]);
                                                                                                                                                i++;
                                                                                                                                                            j++;
                                                                                                                                                                    }

                                                                                                                                                                            Collections.sort(a);

                                                                                                                                                                                    i = r;
                                                                                                                                                                                            j = c;
                                                                                                                                                                                                    int k = 0;

                                                                                                                                                                                                            while (i < mat.length && j < mat[0].length) {
                                                                                                                                                                                                                        mat[i][j] = a.get(k);
                                                                                                                                                                                                                                    i++;
                                                                                                                                                                                                                                                j++;
                                                                                                                                                                                                                                                            k++;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        }
