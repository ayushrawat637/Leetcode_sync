
class Solution {
    static int sum;
    public TreeNode bstToGst(TreeNode root) {
        sum = 0;
        reverseInorder(root);
        return root;
    }
    public void reverseInorder(TreeNode root){
        if(root == null)    return;
        reverseInorder(root.right);
        sum = sum+root.val;
        root.val = sum;
        reverseInorder(root.left);
    }
}