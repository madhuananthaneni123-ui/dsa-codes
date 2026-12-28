class Solution {
    int sol(int i,int j,int[][] dp,int[][] d) {
        int n=d.length;
        int m=d[0].length;
        if(i>=m || j>=n) return Integer.MAX_VALUE;
        if(i==m-1 && j==n-1){
            return dp[i][j]=Math.max(1,1-d[i][j]);
        }
        int right=sol(i,j+1,dp,d);
        int dowm=sol(i+1,j,dp,d);
         }
    public int calculateMinimumHP(int[][] dungeon) {
        
    }
}
