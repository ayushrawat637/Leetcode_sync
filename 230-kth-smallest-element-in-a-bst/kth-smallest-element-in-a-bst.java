// First Approach using array-:

// class Solution {
//     public int kthSmallest(TreeNode root, int k) {
//         if(root==null)  return 0;
//         ArrayList<Integer> arr = new ArrayList<>();
//         inorder(root, arr);
//         return arr.get(k-1);
//     }
//     public void inorder(TreeNode root, ArrayList<Integer> arr){
//         if(root==null)  return;
//         inorder(root.left, arr);
//         arr.add(root.val);
//         inorder(root.right, arr);
//     }
// }

// Second approach using two variables-:

class Solution {
    static int ans;
    static int k2;
    public int kthSmallest(TreeNode root, int k) {
        k2 = k;
        ans = -1;
        inorder(root);
        return ans;
    }
    public void inorder(TreeNode root){
        if(root==null)  return;
        inorder(root.left);
        k2--;
        if(k2==0)   ans = root.val;
        inorder(root.right);
    }
}