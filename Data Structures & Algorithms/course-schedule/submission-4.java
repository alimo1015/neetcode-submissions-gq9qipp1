class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int i = 0; i < numCourses; i++){
            adjList.put(i, new ArrayList<>());
        }
        for(int[] preReq : prerequisites){
            adjList.get(preReq[0]).add(preReq[1]);
        }
        for(int i = 0; i < numCourses; i++){
            if(!dfs(i, adjList, new HashSet<>())){
                return false;
            }
        }
        return true;
    }
    public boolean dfs(int course, Map<Integer, List<Integer>> adjList, Set<Integer> visited){
        if(visited.contains(course)){
            return false;
        }
        visited.add(course);
        for(int nei : adjList.get(course)){
            if(!dfs(nei, adjList, visited)){
                return false;
            }
        }
        visited.remove(course);
        adjList.put(course, new ArrayList<>());
        return true;
    }
}
