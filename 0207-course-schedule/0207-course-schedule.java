class Solution {
    public boolean dfs(int src,boolean[] vis,boolean rec[],int[][] edges){
        vis[src] = true;
        rec[src] = true;

        for(int i=0; i<edges.length; i++){
            int v = edges[i][0];
            int u = edges[i][1];

            if(u==src){
                if(!vis[v]){
                    if(dfs(v,vis,rec,edges)){
                        return true;
                    }
                }
                else if(rec[v]){
                    return true;
                }
            }
        }
        rec[src] = false; 
        return false;

    }

    public boolean canFinish(int n, int[][] edges) {

        boolean[] visited = new boolean[n];
        boolean[] recPath = new boolean[n];

        for(int i=0; i<n; i++)
            if(!visited[i] && dfs(i,visited,recPath,edges)) return false;
        
        return true;

        


    }
}