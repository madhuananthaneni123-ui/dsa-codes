class Solution {
    int get(int n,int k){
        int bit=0;
        if(((1<<k)|n)==n){
            bit=1;
        }
        return bit;
    }
    public int minFlips(int a, int b, int c) {
        int ans=0;
        for(int i=0;i<31;i++) {
            int ab=get(a,i);
            int bb=get(b,i);
            int cb=get(c,i);
            if(cb==1){
                if(ab==0 && bb==0) ans++;
            }
            else{
                if(ab==1) ans++;
                if(bb==1) ans++;
            }
        }
        return ans;
    }
}
