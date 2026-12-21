class Solution {
    public int[] xorQueries(int[] arr, int[][] qu) {
        int n=arr.length;
        int[] dp=new int[n];
        int q=qu.length;
        dp[0]=arr[0];
        for(int i=1;i<n;i++) {
            dp[i]=dp[i-1]^arr[i];
        }
        int[] ans=new int[q];
        for(int i=0;i<q;i++) {
            int l=qu[i][0];
            int r=qu[i][1];
            int h=0;
            if(l==0) h=dp[r];
            else h=dp[r]^dp[l-1];
            ans[i]=h;
        }
        return ans;
    }
}
