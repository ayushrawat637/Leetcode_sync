
class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        int inorder[] = Arrays.copyOf(preorder,preorder.length);
        Arrays.sort(inorder);
        int n = inorder.length;
        return build(0, n-1, 0, n-1, inorder, preorder)  ;  
    }
    public TreeNode build(int prelo, int prehi, int inlo, int inhi, int[] in, int[] pre){
        if(prelo > prehi)   return null;
        int val = pre[prelo];
        TreeNode root = new TreeNode(val);
        int r = 0;
        for(int i = inlo; i <= inhi; i++){
            if(in[i] == val){
                r = i;
                break;
            }
        }
        int cnt = r-inlo;
        root.left = build(prelo+1, prelo+cnt, inlo, r-1, in, pre);
        root.right = build(prelo+cnt+1, prehi, r+1, inhi, in, pre);
        return root;
    }
}