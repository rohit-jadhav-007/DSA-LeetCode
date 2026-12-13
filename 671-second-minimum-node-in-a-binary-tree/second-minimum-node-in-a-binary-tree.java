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
    int secMin = Integer.MAX_VALUE;
    boolean found = false;
    public int findSecondMinimumValue(TreeNode root) {
        int min = root.val;
        dfs(root, min);
        if(!found){
            return -1;
        } else {
            return secMin;
        }
    }

    public void dfs(TreeNode root, int min){
        if(root == null){
            return;
        }

        if(root.val > min){
            secMin = Math.min(secMin, root.val);
            found = true;
            return;
        }

        dfs(root.left, min);
        dfs(root.right, min);
    }
}