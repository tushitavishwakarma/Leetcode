class Solution {
static boolean isSafeToPlace(int row , int col , int n , char[][] board){
     int r = row;
     int c = col;
     while(c >=0 ){
        if(board[r][c] == 'Q') {
            return false;
        }
        c--;
     }
     r = row;
     c= col;


     while(r >= 0 && c >= 0){
        if(board[r][c] == 'Q'){
            return false;
        }
        r = r-1;
        c = c-1;
     }
           r = row;
        c = col;
        while( r< n && c >= 0){

            if(board[r][c] == 'Q'){
                return false;
            }
            r= r+1;
            c = c-1;
        }
        return true;
     }

    static void solve(char[][] board , int n , int col , List<List<String>> ans)
    {
        if(col >= n){
                List<String> temp = new ArrayList<>();
                for(int i =0 ; i<n ; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        for(int row = 0 ; row < n ; row++){
            if(isSafeToPlace(row, col, n, board)) {
                board[row][col] = 'Q';
                solve(board, n, col + 1, ans);
                board[row][col] = '.';;
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        //filled it as empty cells
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < n ; j++ ){
                board[i][j] = '.';
            }
        
        }
          int cols = 0;
          List<List<String>> ans = new ArrayList<>();

          solve(board, n, 0, ans);

         return ans;

    }

}