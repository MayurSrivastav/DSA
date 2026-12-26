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
    List<Integer> list = new ArrayList<>();
    HashMap<Integer,Integer> map = new HashMap<>();
    public TreeNode convertBST(TreeNode root) {
        clist(root);
        Collections.sort(list);
        int n=list.size();
        int sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            sum += list.get(i);
            map.put(list.get(i), sum);
        }
        find(root);
        return root;
    }
    public void clist(TreeNode root){
        if(root == null){
            return;
        }
        clist(root.left);
        list.add(root.val);
        clist(root.right);
    }
    public void find(TreeNode root){
        if(root==null){
            return;
        }
        root.val=map.get(root.val);
        find(root.left);
        find(root.right);
    }
}