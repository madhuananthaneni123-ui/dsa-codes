class Solution {
    int n;
    int m;
    public void dfs(int i,int j,char[][] b,boolean[][] vis) {
        if(i<0 || j<0 || i>=n || j>=m || b[i][j]=='.' || vis[i][j]) return ;
        b[i][j]='.';
        vis[i][j]=true;
        dfs(i-1,j,b,vis);
        dfs(i,j+1,b,vis);
        dfs(i+1,j,b,vis);
        dfs(i,j-1,b,vis);
    }
    public int countBattleships(char[][] b) {
        n=b.length;
        m=b[0].length;
        int ans=0;
        boolean[][] vis=new boolean[n][m];
        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(!vis[i][j] && b[i][j]=='X') {
                    ans++;
                    dfs(i,j,b,vis);
                }
            }
        }
        return ans;
    }
}
