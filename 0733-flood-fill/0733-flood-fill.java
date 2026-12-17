class Solution {
    public void dfs(int[][] img,int sr,int sc,int color,int original){
        int m = img.length;
        int n = img[0].length;

        if(sr<0 || sc<0 || sr>=m || sc>=n){
            return;
        }

        if(img[sr][sc]!=original){
            return;
        }

        img[sr][sc] = color;
            
        dfs(img,sr+1,sc,color,original);
        dfs(img,sr-1,sc,color,original);
        dfs(img,sr,sc+1,color,original);
        dfs(img,sr,sc-1,color,original);        
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if(original == color){
            return image;
        }

        dfs(image,sr,sc,color,original);
        return image;
    }
}