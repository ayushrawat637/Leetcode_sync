
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int sum) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root, arr, ans, sum);
        return ans;
    }
    static void dfs(TreeNode root, ArrayList<Integer> arr, List<List<Integer>> ans, int sum){
        if(root==null)  return;
        arr.add(root.val);
        sum = sum-root.val;

        if(sum==0 && root.left == null && root.right == null){
            ArrayList<Integer> arr2 = new ArrayList<>();
            arr2.addAll(arr);
            ans.add(arr2);
        }
        
        dfs(root.left, arr, ans, sum);
        dfs(root.right, arr, ans, sum);
        arr.remove(arr.size()-1);
    }
}