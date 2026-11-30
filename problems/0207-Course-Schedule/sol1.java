// ==========================================================
// 207. Course Schedule
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 4 ms (Beats 96%)
// Memory     : 46.8 MB (Beats 51%)
// Link       : https://leetcode.com/problems/course-schedule/
// ==========================================================

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] p : prerequisites){
            adj.get(p[1]).add(p[0]);
        }
        int[] visited = new int[numCourses];
        int[] pathVisited = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            if(visited[i] == 0){
                if(dfs(i, adj, visited, pathVisited)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, 
                        int visited[], int pathVisited[]){
        visited[node] = 1;
        pathVisited[node] = 1;
        for(int child : adj.get(node)){
            if(visited[child] == 0){
                if(dfs(child, adj, visited, pathVisited)) return true;
            }
            else if(pathVisited[child] == 1) return true;
        }
        pathVisited[node] = 0;
        return false;
    }
}