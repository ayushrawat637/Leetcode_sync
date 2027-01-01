// Approach 1-:

class Solution {
    public boolean isValidBST(TreeNode root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    public boolean check(TreeNode root, long low, long high){
        if(root==null)  return true;
        if(low<root.val && high>root.val){
            return check(root.left,low, root.val) && check(root.right, root.val, high);
        }
        else    return false;
    }
}

// class Solution {
//     public boolean isValidBST(TreeNode root) {
//         ArrayList<Integer> arr = new ArrayList<>();
//         inorder(root, arr);
//         for(int i=0; i<arr.size()-1; i++){
//             if(arr.get(i)>=arr.get(i+1)) return false;
//         }
//         return true;
//     }
//     public void inorder(TreeNode root, ArrayList<Integer> arr){
//         if(root==null)  return;
//         inorder(root.left, arr);
//         arr.add(root.val);
//         inorder(root.right, arr);
//     }
// }