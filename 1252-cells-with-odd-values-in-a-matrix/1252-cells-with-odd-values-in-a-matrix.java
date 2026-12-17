class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] mat = new int[m][n];
        int[] row = new int[m];
        int[] col = new int[n];
        for (int i = 0; i < indices.length; i++) {
            row[indices[i][0]] += 1;
            col[indices[i][1]] += 1;
        }
        int count = 0;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (row[i] %2 !=0 ^ col[j]%2 != 0) {
                    count += 1;
                }
            }
        }
        return count;
    }
}