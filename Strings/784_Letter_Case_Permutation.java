class Solution {
    List<String> ans;
    public List<String> letterCasePermutation(String s) {
        ans=new ArrayList<>();
        sol(0,s,"");
        return ans;
    }
    void sol(int i,String s,String sub){
        if(i==s.length()){
            ans.add(sub);
            return;
        }
        char c=s.charAt(i);
        if(Character.isLetter(c) ){
            char ap=help(c);
            if(i==0){
                sol(i+1,s,ap+"");
            }
            else{
            sol(i+1,s,sub+ap);
            }
        }
        sol(i+1,s,sub+c);
    }
    char help(char c) {
        int val=c;
        if(val>=97){
            return (char)(c-32);
        }
        return (char)(c+32);
    }
}
