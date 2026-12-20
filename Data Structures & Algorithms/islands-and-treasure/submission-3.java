class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0){
                    q.offer(new int[] {i,j});
                }
            }
        }
        while(!q.isEmpty()){
            int[] temp = q.poll();
            int r = temp[0];
            int c = temp[1];
            for(int[] d : dir){
                int nr = r + d[0];
                int nc = c + d[1];
                if(nr >=0 && nc>=0 && nr<n && nc<m && grid[nr][nc] == Integer.MAX_VALUE){
                    grid[nr][nc] = 1 + grid[r][c];
                    q.offer(new int[] {nr,nc});
                }
            }
        }
        return;
    }
}
