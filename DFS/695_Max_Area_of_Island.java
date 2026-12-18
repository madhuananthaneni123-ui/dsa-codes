class Solution {
    int n;
    int m;
    int max;
    public int maxAreaOfIsland(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        int ans=0;
        boolean[][] vis=new boolean[n][m];
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j]==1){
                    max=0;
                    dfs(i,j,grid,vis);
                    ans=Math.max(ans,max);
                }
            }
        }
        return ans;
    }
    public void dfs(int i,int j,int[][] b,boolean[][] vis) {
        if(i<0 || j<0 || i>=n ||j>=m ||b[i][j]==0 || vis[i][j]) return;
        max++;
        b[i][j]=0;
        vis[i][j]=true;
        dfs(i-1,j,b,vis);
        dfs(i,j+1,b,vis);
        dfs(i+1,j,b,vis);
        dfs(i,j-1,b,vis);
    }
}
