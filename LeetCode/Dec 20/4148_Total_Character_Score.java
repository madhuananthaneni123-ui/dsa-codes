class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char c:word.toCharArray()) {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        int n=limits.length;
        int ans=0;
        for(int i=0;i<n;i++) {
            char c=chars.charAt(i);
            if(hm.containsKey(c)){
                if(hm.get(c)>limits[i]) ans+=limits[i];
                else ans+=hm.get(c);
            }
        }
        return ans;
    }
}
