class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> hm=new HashSet<>();
        for(int i:nums) hm.add(i);
        for(int i=1;i<=1e5;i++){
            if(!hm.contains(i)) return i;
        }
        return 100001;
    }
}
