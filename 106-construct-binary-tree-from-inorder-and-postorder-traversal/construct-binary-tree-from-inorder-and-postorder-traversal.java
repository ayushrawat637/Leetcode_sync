
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        return build(0, n-1, 0, n-1, inorder, postorder);
    }
    public TreeNode build(int postlo, int posthi, int inlo, int inhi, int[] in, int[] post){
        if(postlo > posthi || inlo > inhi) return null;
        int val = post[posthi];
        TreeNode root = new TreeNode(val);
        int r = 0;
        for(int i = inlo; i <= inhi; i++){
            if(in[i] == val){
                r = i;
                break;
            }
        }
        int cnt1 = inhi - r;
        int cnt2 = r - inlo;
        root.left = build(postlo, posthi-cnt1-1, inlo, r-1, in, post);
        root.right = build(postlo-cnt1, posthi-1, r+1, inhi, in, post);
        return root;
    }
}