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
    // public int solve(TreeNode root ){
    //     if(root == null){
    //         return 0;
    //     }
    //     return 1+solve(root.left ) + solve(root.right ); 
    // }
    // public int countNodes(TreeNode root) {
    //     return solve(root );
    // }
    public int countleft(TreeNode root){
        int h =0;
        while(root!= null){
            h++;
            root = root.left;
        }
        return h;
    }
    public int countright(TreeNode root){
        int h =0;
        while(root != null){
            h++;
            root = root.right;
        }
        return h;
    }
    public int countNodes(TreeNode root) {

        if(root == null) return 0;
        int lh = countleft(root);
        int rh = countright(root);

        if(lh == rh){
            return (int)Math.pow(2 , lh)-1;
        }
        return 1+ countNodes(root.left) + countNodes(root.right);
    }
}