class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());

        }
        for(int []p:prerequisites){
            adj.get(p[0]).add(p[1]);
        } 
        boolean[]visited=new boolean[numCourses];
        boolean[]path=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(dfs(i,adj,visited,path)){
                return false;
            }
        }
        return true;
    }
    public boolean dfs(int node,ArrayList<ArrayList<Integer>>adj,boolean[]visited,boolean[]path){
        if(path[node]){
            return true;
        }if(visited[node])return false;
        visited[node]=true;
        path[node]=true;
        for(int nei:adj.get(node)){
            if(dfs(nei,adj,visited,path)){
                return true;
            }
        }
        path[node]=false;
        return false;
    }
}
