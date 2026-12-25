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
    int i, j = -1, ans;
    public int findBottomLeftValue(TreeNode root) {
        j = -1;
        ans = root.val;
        find(root, 0);
        return ans;
    }

    public void find(TreeNode root, int i) {
        if (root == null) {
            return;
        }
        if (i > j) {
            ans = root.val;
            j = i;
        }
        find(root.left, i + 1);
        find(root.right, i + 1);
    }
}