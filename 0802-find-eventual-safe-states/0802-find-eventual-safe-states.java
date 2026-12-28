import java.util.*;

class Solution {
    public boolean dfs(int node,int[][] graph,int[] state){
        if(state[node]!=0){
            return state[node] == 2;
        }

        state[node] = 1;
        for(int i=0; i<graph[node].length; i++){
            if(!dfs(graph[node][i],graph,state)){
                return false;
            }
        }

        state[node] = 2;
        return true;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] state = new int[n];
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(dfs(i,graph,state)){
                result.add(i);
            }
        }
        return result;

    }
}