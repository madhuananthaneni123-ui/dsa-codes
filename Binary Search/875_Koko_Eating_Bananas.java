class Solution {
    int convert(int[] p,int k){
        int h=0;
        int n=p.length;
        for(int i=0;i<n;i++){
            h+=Math.ceil(p[i]/(double)k);
            // System.out.println(h);
        }
        return h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        
        int n=piles.length;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i:piles){
            min=Math.min(i,min);
            max=Math.max(i,max);
        }
        int low=0;
        int high=max;
        int res=0;
        while(low<=high) {
            int mid=(low+high)/2;
            int ans=convert(piles,mid);
            // System.out.println(ans);
            if(ans<=h){
                res=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return res;
    }
}
