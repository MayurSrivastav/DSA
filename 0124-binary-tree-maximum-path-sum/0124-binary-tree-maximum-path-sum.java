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
    public int maxPathSum(TreeNode root) {
        if(root==null){
            return 0;
        }
        int []max={Integer.MIN_VALUE};
        find(root,max);
        return max[0];
    }
    public int find(TreeNode root,int []max){
        if(root==null){
            return 0;
        }
        int left = find(root.left,max);
        int right = find(root.right,max);
        left = Math.max(0, left);
        right = Math.max(0, right);
        max[0]=Math.max(max[0],(root.val+left+right));
        return root.val+Math.max(left,right);
    }
}