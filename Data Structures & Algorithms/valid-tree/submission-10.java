class Solution {
    Set<Integer> visited = new HashSet<>();
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int i = 0; i < n; i++){
            adjList.put(i, new ArrayList<>());
        }

        for(int[] edge : edges){
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }

        return dfs(0, -1,  adjList, new HashSet<>()) && visited.size() == n;
    }
    public boolean dfs(int node, int prev, Map<Integer, List<Integer>> adjList, Set<Integer> visiting){
        if(visiting.contains(node)){
            return false;
        }

        visiting.add(node);
        for(int nei : adjList.get(node)){
            if(nei == prev){
                continue;
            }
            if(!dfs(nei, node, adjList, visited)){
                return false;
            }
        }
        visiting.remove(node);
        adjList.put(node, new ArrayList<>());
        visited.add(node);
        return true;
    }
}

