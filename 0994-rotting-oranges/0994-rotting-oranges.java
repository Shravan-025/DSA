import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int fresh = 0;
        int minutes = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                    grid[i][j] = 0;
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        
        
        int[] dRow = {-1,1,0,0};
        int[] dCol = {0,0,1,-1};

        while(!q.isEmpty() && fresh>0){
            minutes++;
            int n = q.size();

            for(int i=0; i<n; i++){
                int[] cell = q.poll();
                int row = cell[0];
                int col = cell[1];

                for(int j=0; j<4; j++){
                    int nextRow = row + dRow[j];
                    int nextCol = col + dCol[j];

                    if(nextRow>=0 && nextCol>=0 && nextRow<rows && nextCol<cols && grid[nextRow][nextCol]==1){
                        fresh--;
                        q.offer(new int[]{nextRow,nextCol});
                        grid[nextRow][nextCol] = 2;
                    }
                }
            }
        }

        

        return (fresh==0)?minutes:-1;

          
    }
}