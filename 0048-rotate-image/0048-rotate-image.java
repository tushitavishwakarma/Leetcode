class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        
        int[][] arr1 = new int [n][n];
        for(int i =0 ; i < n ; i++){
            for(int j = 0 ; j < n ; j++){
                arr1[i][j] = matrix[n-j-1][i];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = arr1[i][j]; 
            }
        }  
    }
}