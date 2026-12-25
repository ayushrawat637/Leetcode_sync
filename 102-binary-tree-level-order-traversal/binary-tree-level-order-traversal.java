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
    public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> ans = new ArrayList<>();
            dfs(root, ans, 0);
            return ans;
        }
    static void dfs(TreeNode root, List<List<Integer>> ans, int level){
        if(root==null)  return;
        if(level==ans.size()){
            ArrayList<Integer> arr = new ArrayList<>();
            ans.add(arr);
        }
        List<Integer> arr = ans.get(level);
        arr.add(root.val);
        dfs(root.left, ans, level+1);
        dfs(root.right, ans, level+1);
    }
}
