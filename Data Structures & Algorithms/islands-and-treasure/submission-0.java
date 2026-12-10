class Solution {
    public void islandsAndTreasure(int[][] grid) {
     Queue<int[]>q=new LinkedList<>();
     int row=grid.length;
     int col=grid[0].length;
     for(int r=0;r<row;r++){
        for(int c=0;c<col;c++){
            if(grid[r][c]==0){
                q.offer(new int[]{r,c});
            }
        }
     }
     int[][]dirs={
        {1,0},
        {-1,0},
        {0,1},
        {0,-1}
     };
     while(!q.isEmpty()){
        int []curr=q.poll();
        int r=curr[0];
        int c=curr[1];
        for(int[]d:dirs){
            int nr=r+d[0];
            int nc=c+d[1];
            if(nr<0||nc<0||nr>=row||nc>=col||grid[nr][nc]!=2147483647){
                continue;
            }
            grid[nr][nc]=grid[r][c]+1;
            q.offer(new int[]{nr,nc});

        }
     }
    }
}
