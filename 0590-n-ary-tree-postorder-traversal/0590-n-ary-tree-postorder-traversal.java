/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
}
*/

class Solution {
    List<Integer> list = new ArrayList<>();
    public List<Integer> postorder(Node root) {
        if(root==null){
            return list;
        }
        order(root);
        return list;
    }
    public void order(Node root) {
        if(root==null){
            return;
        }
        if(root.children!=null){
            for(Node c : root.children){
                order(c);
            }
        }
        list.add(root.val);
    }
}