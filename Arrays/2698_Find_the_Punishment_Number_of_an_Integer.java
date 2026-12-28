class Solution {
    boolean can(int n,int tar) {
        if(n<tar || tar<0) return false;
        if(tar==n) return true;
        return can(n/10,tar-(n%10))
                ||can(n/100,tar-(n%100))
                ||can(n/1000,tar-(n%1000));
    }
    public int punishmentNumber(int n) {
        int ans=0;
        for(int i=1;i<=n;i++) {
            int sq=i*i;
            if(can(sq,i)) ans+=sq;
        }
        return ans;
    }
}
