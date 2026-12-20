import java.util.*;

class Solution {
    public void dfs(int[][] grid,int sr,int sc){
        int row = grid.length;
        int column = grid[0].length;

        if(sr<0 || sc<0 || sr>=row || sc>=column){
            return;
        }
        if(grid[sr][sc]==1){
            grid[sr][sc] = 0;

            dfs(grid,sr+1,sc);
            dfs(grid,sr-1,sc);
            dfs(grid,sr,sc+1);
            dfs(grid,sr,sc-1);
        }

           
    }

    public int numEnclaves(int[][] grid) {
        int row = grid.length;
        int column = grid[0].length;
        int result = 0;
        

        for(int i=0; i<row; i++){
            if(grid[i][0]==1){
                dfs(grid,i,0);
            }
            if(grid[i][column-1]==1){
                dfs(grid,i,column-1);
            }
        }

        for(int i=0; i<column; i++){
            if(grid[0][i]==1){
                dfs(grid,0,i);
            }
            if(grid[row-1][i]==1){
                dfs(grid,row-1,i);
            }
        }

        for(int i=0; i<row; i++){
            for(int j=0; j<column; j++){
                if(grid[i][j]==1){
                    result++;
                }
            }
        }

        return result;
    }
}