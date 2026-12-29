
class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null){
            TreeNode t = new TreeNode(val);
            root = t;
            return root;
        }
        attach(root, val);
        return root;
    }
    void attach(TreeNode root, int val){
        if(root==null)  return;
        if(root.left==null && root.right==null){
            TreeNode t = new TreeNode(val);
            if(root.val<val)root.right = t;
            else root.left = t;
            return;
        }
        if(root.val<val){
            if(root.right==null){
                TreeNode t = new TreeNode(val);
                root.right = t;
                return;
            }
            attach(root.right, val);
        }
        else{
            if(root.left==null){
                TreeNode t = new TreeNode(val);
                root.left = t;
                return;
            }
            attach(root.left, val);
        }
    }
}