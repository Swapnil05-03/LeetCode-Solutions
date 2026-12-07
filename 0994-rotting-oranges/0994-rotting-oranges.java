class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i , j});
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int time = 0;
        int[] dx = {-1 , 1, 0 , 0};
        int[] dy = {0 , 0 , -1 , 1};
        while(!q.isEmpty() && fresh > 0){
            int size = q.size();
            for(int i = 0; i < size; i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int d = 0; d < 4; d++){
                    int nr = r + dx[d];
                    int nc = c + dy[d];

                    if(nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        fresh--;
                        q.add(new int[]{nr , nc});
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
}