class Solution {
    public String intToRoman(int num) {
        String[] ro={"M","CM","D","CD","C","XC","L","XL","X","IX","VI","V","IV","I"};
        int[] ans={1000,900,500,400,100,90,50,40,10,9,6,5,4,1};
        StringBuilder st=new StringBuilder();
        int n=ro.length;
        for(int i=0;i<n;i++) {
            if(num==0) break;
            while(num>=ans[i]) {
                st.append(ro[i]);
                num-=ans[i];
            }
        }
        return st.toString();
    }
}
