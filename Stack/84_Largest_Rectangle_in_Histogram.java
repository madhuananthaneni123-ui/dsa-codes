class Solution {
    public int largestRectangleArea(int[] h) {
        Stack<Integer> st=new Stack<>();
        int n=h.length;
        int best=0;
        for(int i=0;i<n;i++) {
            while(!st.isEmpty() && h[st.peek()]>h[i]) {
                int in=st.pop();
                int w=st.isEmpty()?i:i-st.peek()-1;
                best=Math.max(best,h[in]*w);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int in=st.pop();
            int w=st.isEmpty()?n:n-st.peek()-1;
            best=Math.max(best,h[in]*w);
        }
        return best;
    }
}
