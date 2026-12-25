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
    HashMap<Integer,Integer> map =new HashMap<>();
    public int[] findMode(TreeNode root) {
        find(root);
        int max=0;
        for(int x : map.values()){
            if(x>max){
                max=x;
            }
        }
        List<Integer> list = new ArrayList<>();
        for(int x : map.keySet()){
            if(map.get(x)==max){
                list.add(x);
            }
        }
        int ans[] = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
    public void find(TreeNode root){
        if(root==null){
            return;
        }
        map.put(root.val,map.getOrDefault(root.val,0)+1);
        find(root.left);
        find(root.right);
    }
}