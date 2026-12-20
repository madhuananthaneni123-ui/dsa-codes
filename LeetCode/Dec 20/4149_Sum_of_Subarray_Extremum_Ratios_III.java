class Solution {
    public long extremumRatioSum(int[] nums) {
        int n=nums.length;
        long ans=0;
        long[] pre=new long[n];
        pre[0]=1;
        ans=1;
        for(int i=1;i<n;i++) {
            if(nums[i]==nums[i-1]) pre[i]=pre[i-1]+1;
            else pre[i]=1;
            ans+=pre[i];
        }
        return ans;
    }
}                                  
