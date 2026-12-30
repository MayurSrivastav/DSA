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
    int ans=0;
    public int findTilt(TreeNode root) {
        if(root==null){
            return 0;
        }
        find(root);
        return ans;
    }
    public int find(TreeNode root) {
        if(root==null){
            return 0;
        }
        int l = find(root.left);
        int r = find(root.right);
        ans+=Math.abs(l-r);
        return root.val+l+r;
    }
}