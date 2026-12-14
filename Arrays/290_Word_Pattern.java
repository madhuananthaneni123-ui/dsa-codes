class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words=s.trim().split("\\s+");
        int p=pattern.length();
        int n=words.length;
        if(p!=n) return false;
        HashMap<Character,String> hm=new HashMap<>();
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<n;i++) {
            char c=pattern.charAt(i);
            if(!hm.containsKey(c)){
                hm.put(c,words[i]);
                if(set.contains(words[i])) return false;
                else  set.add(words[i]);
            }
            else{
                if(!hm.get(c).equals(words[i])) return false;
            }
        }
        return true;
    }
}
