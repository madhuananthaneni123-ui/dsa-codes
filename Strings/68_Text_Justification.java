class Solution {
    public List<String> fullJustify(String[] w, int max) {
        StringBuilder st=new StringBuilder(w[0]);
        List<String> ans=new ArrayList<>();
        int c=1;
        for(int i=1;i<w.length;i++) {
            String q= w[i];
            if(st.length()+q.length()+1>max) {
                if(st.length()==max) {
                    ans.add(st.toString());
                }
                else{
                    int sp=max-st.length();
                    int n=c-1;
                    if(n==0){
                        while(sp-->0){
                            st.append(" ");
                        }
                    }
                    else{
                        int ad=sp/n;
                        int e=sp%n;
                        int pos=0;
                        for(int j=0;j<n;j++) {
                             pos=st.indexOf(" ",pos);
                              int ea=ad+(j<e?1:0);
                              for(int k=0;k<ea;k++){
                                st.insert(pos," ");
                              }
                              pos+=ea+1;
                        }
                    }
                    ans.add(st.toString());
                }
                st.setLength(0);
                st.append(q);
                c=1;
            }
            else{
                st.append(" "+q);
                c++;
            }
        }
        if(st.length()>0) {
            while(st.length()<max) st.append(" ");
            ans.add(st.toString());
        }
        return ans;
    }
}
