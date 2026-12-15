class Solution {
    public void dfs(int[][] graph,int[] visited,int start){
        visited[start] = 1;
        int n = graph.length;
        for(int i=0; i<n; i++){
            if(graph[start][i]==1 && visited[i]==0){
                dfs(graph,visited,i);
            }
        }

        return;
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected[0].length;
        int ans = 0;
        int[] visited = new int[n];
        

        for(int i=0; i<n; i++){
            if(visited[i]==0){
                dfs(isConnected,visited,i);
                ans = ans + 1;
            }
        }

        return ans;
    }
}