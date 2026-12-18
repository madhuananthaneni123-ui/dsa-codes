class Solution {
    int n;
    int m;
    public int numIslands(char[][] grid) {
         n=grid.length;
         m=grid[0].length;
        int cnt=0;
        boolean[][] vis=new boolean[n][m];
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j]=='1'){
                    dfs(i,j,grid,vis);
                    cnt++;
                }
                System.out.println(grid[i][j]);
            }
        }
        return cnt;
    }
    public void dfs(int i,int j,char[][] b,boolean[][] vis) {
        if(i<0 ||j<0 || i>=n || j>=m || b[i][j]=='0' || vis[i][j]) return ;
        vis[i][j]=true;
        b[i][j]='0';
        dfs(i-1,j,b,vis);
        dfs(i,j+1,b,vis);
        dfs(i+1,j,b,vis);
        dfs(i,j-1,b,vis);
    }
}
