class Solution {
    static final int n=5000000;
    static boolean[] dp=new boolean[n+1];
    static int[] pre=new int[n+1];
   static {
        Arrays.fill(dp,true);
        dp[0]=false;
        dp[1]=false;
        for(int i=2;i*i<=n;i++) {
            if(dp[i]) {
                for(int j=i*i;j<=n;j+=i) {
                    dp[j]=false;
                }
            }
        }
        pre[0]=0;
        pre[1]=0;
        pre[2]=1;
        for(int i=3;i<=n;i++){
            if(dp[i]) {
                pre[i]=pre[i-1]+1;
            }
            else pre[i]=pre[i-1];
            // System.out.println(pre[i]);
        }
    }
        public static int countPrimes(int n) {
        return dp[n]?pre[n]-1:pre[n];
    }
}
