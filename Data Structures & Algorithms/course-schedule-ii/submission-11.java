class Solution {
    List<Integer> result = new ArrayList<>();
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int i = 0; i < numCourses; i++){
            adjList.put(i, new ArrayList<>());
        }
        for(int[] prereq : prerequisites){
            adjList.get(prereq[0]).add(prereq[1]);
        }
        for(int i = 0; i < numCourses; i++){
            if(!dfs(i, adjList, new HashSet<>())){
                return new int[]{};
            }
        }
        int[] res = new int[result.size()];
        for(int i = 0; i < result.size(); i++){
            res[i] = result.get(i);
        }
        return res;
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
        adjList.put(course,new ArrayList<>());
        if(!result.contains(course)){
            result.add(course);
        }
        return true;
    }
}
