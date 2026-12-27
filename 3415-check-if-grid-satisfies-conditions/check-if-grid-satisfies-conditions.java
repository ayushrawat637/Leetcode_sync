class Solution {
    public boolean satisfiesConditions(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(i+1 < n){
                    if(mat[i][j]!=mat[i+1][j])  return false;
                }
                if(j+1 < m){
                    if(mat[i][j]==mat[i][j+1])  return false;
                }
            }
        }
        return true;
    }
}