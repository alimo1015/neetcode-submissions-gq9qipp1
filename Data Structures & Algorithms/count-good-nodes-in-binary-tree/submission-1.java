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
    int res = 0;
    public int goodNodes(TreeNode root) {
        dfs(root, root.val);
        return res;
    }
    public void dfs(TreeNode node, int max){
        if(node == null){
            return;
        }
        if(node.val >= max){
            res++;
            dfs(node.left, node.val);
            dfs(node.right, node.val);
        } else{
            dfs(node.left, max);
            dfs(node.right, max);
        }
    }
}
