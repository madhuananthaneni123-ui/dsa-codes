class Solution {
    List<String> ans;
    public List<String> wordBreak(String s, List<String> wordDict) {
        ans=new ArrayList<>();
        HashSet<String> hm=new HashSet<>();
        for(String i:wordDict) hm.add(i);
        sol(0,s,"","",hm);
        return ans;
    }
    void sol(int i,String str,String s,String m,HashSet<String> hm) {
        if(i>=str.length()){
            if(s.length()==0){
                ans.add(m);
            }
            return;
        }
        char c=str.charAt(i);
        s+=c;
        if(hm.contains(s)){
            if(m.length()==0){
            sol(i+1,str,"",s,hm);
            }
            else{
                sol(i+1,str,"",m+" "+s,hm);
            }
        }
        sol(i+1,str,s,m,hm);
    }
}
