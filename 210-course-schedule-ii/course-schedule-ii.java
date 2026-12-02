class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int V=numCourses;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][1];
            int v=prerequisites[i][0];
            adj.get(u).add(v);
        }
        int indegree[]=new int[V];
        for(int i=0;i<V;i++){
            for(int adjNode:adj.get(i)){
                indegree[adjNode]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<V;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        int ans[]=new int[V];
        int j=0;
        while(!q.isEmpty()){
            int node=q.poll();
            ans[j]=node;
            j++;
            for(int adjNode:adj.get(node)){
                indegree[adjNode]--;
                if(indegree[adjNode]==0){
                    q.add(adjNode);
                }
            }
        }
        if(j!=V){
            return new int[0];
        }
        return ans;
    }
}