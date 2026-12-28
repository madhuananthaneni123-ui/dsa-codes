/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<String> li;
    public String smallestFromLeaf(TreeNode root) {
        if(root==null) return "";
        li=new ArrayList<>();
        sol(root,"");
        Collections.sort(li,(a,b)->{ return a.compareTo(b);});
        System.out.println(li);
        return li.get(0);
    }
    void sol(TreeNode root,String st) {
        st+=(char)('a'+root.val);
        // st.deleteCharAt(st.length()-1);
        if(root.left==null && root.right==null){
            // System.out.println(st);
            StringBuilder s=new StringBuilder(st).reverse();
            li.add(s.toString());
            return;
        }
        if(root.left!=null) {
            sol(root.left,st);
        }
        if(root.right!=null) 
        {
            sol(root.right,st);
        }
    }
}
