

class Solution {
    public void flatten(TreeNode root) {
        if(root == null)    return;
        TreeNode l = root.left;
        TreeNode r = root.right;
        root.left = null;
        root.right = null;
        flatten(l);
        flatten(r);
        root.right = l;
        TreeNode last = root;
        while(last.right!=null){
            last = last.right;
        }
        last.right = r;
    }
}