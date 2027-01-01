class Solution {
    int sol(int[] arr) {
        int n=arr.length;
        Stack<Integer> st=new Stack<>();
        int best=0;
        for(int i=0;i<n;i++) {
            while(!st.isEmpty() && arr[st.peek()]>arr[i]) {
                int ele=arr[st.pop()];
                int nse=i;
                int pse=st.isEmpty()?-1:st.peek();
                best=Math.max(best,ele*(nse-pse-1));
            }
            st.push(i);
        }
        while(!st.isEmpty()) {
            int ele=arr[st.pop()];
            int nse=n;
            int pse=st.isEmpty()?-1:st.peek();
            best=Math.max(best,ele*(nse-pse-1));
        }
        return best;
    }
    public int maximalRectangle(char[][] matrix) {
        int n=matrix[0].length;
        int m=matrix.length;
        int[] arr=new int[n];
        int best=0;
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                if(matrix[i][j]=='1') arr[j]=arr[j]+1;
                else arr[j]=0;
                // System.out.print(arr[j]+" ");
            }
            best=Math.max(best,sol(arr));
        }
        return best;
    }
}
