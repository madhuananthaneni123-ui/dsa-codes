class Solution {
    public int maxLevel(int o, int f, int s, int t) {
        int x=o;
       while(t>=f && x<70){
               t-=f;
               x++;
       }
        // System.out.println(t);
        while(t>=s && x>=70) {
                t-=s;
                x++;
        }
        
        return Math.min(100,x);
    }
}
