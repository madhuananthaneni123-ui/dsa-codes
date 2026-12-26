class Solution {
    public int maxFreq(String s, int m, int min, int max) {
        int n=s.length();
        // max=Math.min(26,max);
        int cnt=0;
        HashMap<String,Integer> hm=new HashMap<>();
        for(int i=min;i<=max;i++) {
            HashMap<Character,Integer> set=new HashMap<>();
            for(int k=0;k<i;k++) set.put(s.charAt(k),set.getOrDefault(s.charAt(k),0)+1);
            if(set.size()<=m){
                hm.put(s.substring(0,i),1);
            }
            int win=i;
            int j=0;
            while(win<n) {
            //  System.out.println(l);
            char re=s.charAt(j);
            char ad=s.charAt(win);
               win++;
               j++;
            String l=s.substring(j,win);
            set.put(re,set.get(re)-1);
            if(set.get(re)==0) set.remove(re);
            set.put(ad,set.getOrDefault(ad,0)+1);
               if(set.size()<=m){
                // System.out.println(set.size());
            hm.put(l,hm.getOrDefault(l,0)+1);
            }
            }
        }
        for(String o:hm.keySet()) cnt=Math.max(cnt,hm.get(o));
        // System.out.println(hm);
        return cnt;
    }
}
