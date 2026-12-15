class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] arr = new int[m][n];
        for(int[] ans : indices){
            int r = ans[0];
            int c = ans[1];

            for(int j = 0; j < n; j++){
                arr[r][j]++;
            }
            for(int i = 0; i < m; i++){
                arr[i][c]++;
            }
        }
        int count = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(arr[i][j] % 2 != 0) count++;
            }
        }
        return count;
    }
}