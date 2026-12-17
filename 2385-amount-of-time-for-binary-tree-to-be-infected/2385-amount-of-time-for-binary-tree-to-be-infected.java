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
class Pair{
    TreeNode node;
    int time=0;
    Pair(TreeNode node, int time){
        this.node=node;
        this.time=time;
    }
}

class Solution {
    static TreeNode x;
    static HashMap<TreeNode,TreeNode> parent;
    public int amountOfTime(TreeNode root, int start) {
        x=null;
        parent = new HashMap<>();
        dfs(root,start);
        HashSet<TreeNode> burnt = new HashSet<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(x,0));
        burnt.add(x);
        int finalTime=0;
        while(!q.isEmpty()){
            Pair front = q.remove();
            TreeNode node = front.node;
            int dist = front.time;
            finalTime=Math.max(finalTime,dist);
            if(node.left!=null && !burnt.contains(node.left)){
                q.add(new Pair(node.left,dist+1));
                burnt.add(node.left);
            }
            if(node.right!=null && !burnt.contains(node.right)){
                q.add(new Pair(node.right,dist+1));
                burnt.add(node.right);
            }
            if(parent.containsKey(node) && !burnt.contains(parent.get(node))){
                q.add(new Pair(parent.get(node),dist+1));
                burnt.add(parent.get(node));
            }
        }
        return finalTime;
    }

    public void dfs(TreeNode root, int start){
        if(root==null) return;
        if(root.val==start) x=root;
        if(root.left!=null) parent.put(root.left,root);
        if(root.right!=null) parent.put(root.right,root);
        dfs(root.left,start);
        dfs(root.right,start);
    }
}