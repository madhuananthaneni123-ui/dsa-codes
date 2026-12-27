class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,Deque<Integer>> hm=new HashMap<>();
        int n=t.length();
        for(int i=0;i<n;i++) {
            char c=t.charAt(i);
            if(hm.containsKey(c)) {
                hm.get(c).offer(i);
            }
            else{
                hm.put(c,new ArrayDeque<>());
                hm.get(c).offer(i);
            }
        }
        long ans=0;
        for(int i=0;i<n;i++) {
            char c=s.charAt(i);
            int ind=hm.get(c).poll();
            ans+=Math.abs(ind-i);
        }
        return ans;
    }
}
