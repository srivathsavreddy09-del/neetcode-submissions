class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]>q=new LinkedList<>();
        int fresh=0,min=0;
        int rows=grid.length;
        int cols=grid[0].length;
        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                if(grid[r][c]==2)q.offer(new int[]{r,c});
                else if(grid[r][c]==1)fresh++;
            }
        }
        int[][]dirs={{0,-1},{0,1},{1,0},{-1,0}};
        while(!q.isEmpty()&&fresh>0){
            int size=q.size();
            while(size-->0){
                int []cur=q.poll();
                for(int []d:dirs){
                    int nr=cur[0]+d[0];
                    int nc=cur[1]+d[1];
                    if(nr<0||nc<0||nr>=rows||nc>=cols||grid[nr][nc]!=1){
                        continue;
                    }
                        grid[nr][nc]=2;
                        fresh--;
                        q.offer(new int[]{nr,nc});
                }
            }
            min++;
        }
        return fresh==0?min:-1;
    }

}