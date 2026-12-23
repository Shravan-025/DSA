class Solution {

    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        Queue<int[]> q = new LinkedList<>();
        //Traverse Left and Right Border
        for(int i=0; i<rows; i++){
            if(board[i][0]=='O'){
                q.offer(new int[]{i,0});
                board[i][0] = '#';
            }
            if(board[i][cols-1]=='O'){
                q.offer(new int[]{i,cols-1});
                board[i][cols-1] = '#';
            }
        }
        //Traverse Top and Bottam Border
        for(int i=0; i<cols; i++){
            if(board[0][i]=='O'){
                q.offer(new int[]{0,i});
                board[0][i] = '#';
            }
            if(board[rows-1][i]=='O'){
                q.offer(new int[]{rows-1,i});
                board[rows-1][i] = '#';
            }
        }

        int[] dRow = {-1,1,0,0};
        int[] dCol = {0,0,1,-1};
 
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int row = cell[0];
            int col = cell[1];

            for(int i=0; i<4; i++){
                int nextRow = row + dRow[i];
                int nextCol = col + dCol[i];

                if(nextRow>=0 && nextRow<rows && nextCol>=0 && nextCol<cols && board[nextRow][nextCol]=='O'){
                    q.offer(new int[]{nextRow,nextCol});
                    board[nextRow][nextCol] = '#';
                }
            }
        }

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
                if(board[i][j]=='#'){
                    board[i][j]='O';
                }
            }
        }
        
        return; 
    }
}