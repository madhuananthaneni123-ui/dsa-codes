class Solution {
    public int findMinArrowShots(int[][] p) {
        Arrays.sort(p,(a,b)->{
            return Integer.compare(a[1],b[1]);
        });
        int n=p.length;
        if(n==1) return 1;
        int ar=0;
        long last=Long.MIN_VALUE;
        for(int i=0;i<n;i++) {
            if((long)p[i][0]>last){
                ar++;
                 last=p[i][1];               
            }
        }
        return ar;
    }
}
