class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=n;i++) list.add(i);
        int[] fact=new int[n];
        fact[0]=1;
        for(int i=1;i<n;i++) {
            fact[i]=fact[i-1]*i;
        }
        k--;
        StringBuilder st=new StringBuilder();
        for(int i=n-1;i>=0;i--) {
            int id=k/fact[i];
            st.append(list.remove(id));
            k=k%fact[i];
        }
        return st.toString();
    }
}
