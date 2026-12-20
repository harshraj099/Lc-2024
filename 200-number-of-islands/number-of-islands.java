class Solution {

    void solve(int i, int j, int[][]vis, char[][] grid){
        int [][]dirc={{0,1},{1,0},{-1,0},{0,-1}};

        Queue<int[]>q=new LinkedList<>();
        q.offer(new int[]{i,j});
        while(!q.isEmpty()){
            int r = q.peek()[0]; // Read front row without removing
            int c = q.peek()[1]; // Read front col without removing
            q.remove();     

            for(int k=0;k<4;k++){
                int row=dirc[k][0];
                int col=dirc[k][1];

                int nrow=r+row, ncol=c+col;

                if(nrow>=0 && nrow<grid.length && ncol>=0 && ncol< grid[0].length && grid[nrow][ncol]=='1' && vis[nrow][ncol]==0){
                        vis[nrow][ncol]=1;
                        q.offer(new int[]{nrow,ncol});
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n=grid.length, m = grid[0].length;

        int [][]vis=new int[n][m];

        int ct=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                    if(grid[i][j]=='1' &&  vis[i][j]==0){
                        ct++;
                        vis[i][j]=1;
                        solve(i,j,vis,grid);
                    }
            }
        }

            return  ct;
    }
}