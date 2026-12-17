class Solution {
    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] rowof = new int[m*n +1];
        int[] colof = new int [m*n +1];
        for(int i = 0;i<mat.length;i++) {
            for(int j = 0;j<mat[i].length;j++) {
                rowof[mat[i][j]] = i;
                colof[mat[i][j]] = j;
            }
        }
        int[] rowcount = new int[m];
        int[] colcount = new int[n];
        for(int i = 0;i<arr.length;i++) {
            int v = arr[i];
            int r = rowof[v];
            int c = colof[v];
            rowcount[r]++;
            colcount[c]++;
            if(rowcount[r]>=n || colcount[c]>=m) {
                return i;
            }
        }
        return -1;
    }
}