/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if((root.val == p.val) || (root.val == q.val))  return root;
        boolean pLiesInLeft = exists(root.left, p);
        boolean qLiesInLeft = exists(root.left, q);
        if(pLiesInLeft && qLiesInLeft)  return(lowestCommonAncestor(root.left,p,q));
        else if(!pLiesInLeft && !qLiesInLeft)   return(lowestCommonAncestor(root.right,p,q));
        else return root;
    }
    boolean exists(TreeNode root, TreeNode n){
        if(root==null)  return false;
        if(root.val==n.val) return true;
        return exists(root.left, n) || exists(root.right,n);
    }
}