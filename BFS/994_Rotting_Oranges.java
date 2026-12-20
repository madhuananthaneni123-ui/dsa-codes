class Solution {
    class pair{
        int x;
        int y;
        pair(int x,int y) {
            this.x=x;
            this.y=y;
        }
    }
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int fresh=0;
        int ans=0;
        Queue<pair> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++) {
                if(grid[i][j]==2){
                    q.add(new pair(i,j));
                }
                else if(grid[i][j]==1) fresh++;
            }
        }
        int[][] dir={{-1,0},{0,1},{1,0},{0,-1}};
        while(!q.isEmpty() && fresh>0) {
            int l=q.size();
            for(int i=0;i<l;i++) {
                pair p=q.remove();
                int x=p.x;
                int y=p.y;
                for(int[] nr:dir) {
                    int cux=nr[0]+x;
                    int cuy=nr[1]+y;
                    if(cux>=0 && cuy>=0 && cux<n && cuy<m && grid[cux][cuy]==1) {
                        fresh--;
                        grid[cux][cuy]=2;
                        q.add(new pair(cux,cuy));
                    }
                }
            }
            ans++;
        }
        return fresh==0?ans:-1;
    }
}
