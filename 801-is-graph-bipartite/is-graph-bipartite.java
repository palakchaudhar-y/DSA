class Solution {
    public boolean isBipartite(int[][] graph) {
       int v=graph.length;
       int[] col=new int[v];
       Arrays.fill(col,-1);
       for(int i=0;i<v;i++){
        if(col[i]==-1){
            if(!dfs(i,graph,col,0)){
                return false;
            }
        }
       }
    return true;
    }
    public boolean dfs(int node,int[][] graph,int[] col,int color){
        col[node]=color;
        for(int it:graph[node]){
            if(col[it]==-1){
                if(!dfs(it,graph,col,1-color)) {
                    return false;
                }
            }
            else if(col[it]==color){
                return false;
            }
        }
        return true;
    }
}