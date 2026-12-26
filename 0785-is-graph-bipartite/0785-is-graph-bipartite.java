class Solution {
    public boolean dfs(int[][] graph,int start,int color,int[] arr){
        int[] list = graph[start];
        arr[start] = color;

        for(int i=0; i<graph[start].length; i++){
            int neighbour = graph[start][i];

            if(arr[neighbour] == -1){
                if(!dfs(graph,neighbour,1-color,arr)){
                    return false;
                }
            }
            else if(arr[neighbour]==color){
                return false;
            }
            
        }
        return true;

    }

    public boolean isBipartite(int[][] graph) {
        int vertices = graph.length;

        int[] colorBucket = new int[vertices];
        Arrays.fill(colorBucket,-1);

        for(int i=0; i<vertices; i++){
            if(colorBucket[i] == -1){
                if(!dfs(graph,i,0,colorBucket)){
                    return false;
                }
            }
        }

        return true;
    }
}