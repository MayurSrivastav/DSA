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
    List<Integer> list =new ArrayList<>();
    public int getMinimumDifference(TreeNode root) {
        find(root);
        Collections.sort(list);
        int diff=Integer.MAX_VALUE;
        for(int i=1;i<list.size();i++){
            diff=Math.min(diff,(list.get(i)-list.get(i-1)));
        }
        return diff;
    }
    public void find(TreeNode root){
        if(root==null){
            return;
        }
        list.add(root.val);
        find(root.left);
        find(root.right);
    }
}