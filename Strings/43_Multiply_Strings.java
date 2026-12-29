class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")) return "0";
        int n=num1.length();
        int m=num2.length();
        int[] pos=new int[n+m];
        int k=0,cnt=0;
        for(int i=n-1;i>=0;i--) {
            int car=0;
            k=cnt;
            for(int j=m-1;j>=0;j--) {
                int sum=car;
                sum+=(int)(num1.charAt(i)-'0')*(int)(num2.charAt(j)-'0');
                int mu=pos[k]+sum;
                pos[k]=(mu)%10;
                car=mu/10;
                k++;
            }
            while(car!=0) {
                int mu=pos[k]+car;
                pos[k]=mu%10;
                car=mu/10;
                k++;
            }
            cnt++;
        }
        StringBuilder st=new StringBuilder();
        for(int i:pos) st.append(i);
        String s=st.toString().replaceAll("0+$","");
        StringBuilder t=new StringBuilder(s).reverse();
        return t.toString();
    }
}
