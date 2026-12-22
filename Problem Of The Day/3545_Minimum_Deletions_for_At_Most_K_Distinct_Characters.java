class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char c:s.toCharArray()) {
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        List<Character> li=new ArrayList<>();
        for(char c:hm.keySet()){
            li.add(c);
        }
        int n=li.size();
        Collections.sort(li,(a,b)->{
            return hm.get(a)-hm.get(b);
        });
        int cnt=0,i=0;
        while(i<(n-k)){
            cnt+=hm.get(li.get(i));
            i++;
        }
        return cnt;
    }
}
