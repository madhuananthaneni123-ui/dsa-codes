class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] ans=new int[101];
        for(int i:bulbs) {
            if(ans[i]==0) ans[i]=1;
            else ans[i]=0;
        }
        List<Integer> a=new ArrayList<>();
        for(int i=1;i<101;i++) {
            if(ans[i]==1) a.add(i);
        }
        return a;
    }
}
