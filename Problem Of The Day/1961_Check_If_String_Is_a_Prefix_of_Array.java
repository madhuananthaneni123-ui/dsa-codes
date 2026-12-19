class Solution {
    public boolean check(String s,String q) {
        return s.startsWith(q);
    }
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        int m=s.length();
        int j=0;
        for(int i=0;i<n;i++) {
            if(j>=m) return true;
            int k=words[i].length();
            
            String q=s.substring(j);
            j+=k;
            // System.out.println(q+" "+words[i]);
            if(!check(q,words[i])) return false;
        }
        return j==m;
        
    }
}
