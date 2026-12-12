class Solution {
    Set<Integer> visited = new HashSet<>();
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for(int i = 0; i < n; i++){
            adjList.put(i, new ArrayList<>());
        }
        for(int[] edge : edges){
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
       int res = 0;
       for(int i = 0; i < n; i++){
        if(visited.contains(i)){
            continue;
        }
        res++;
        dfs(i,i-1, adjList);
       }
       return res;
    }
    public void dfs(int node, int prev, Map<Integer, List<Integer>> adjList){
        visited.add(node);
        for(int nei : adjList.get(node)){
            if(nei == prev || visited.contains(nei)){
                continue;
            }
            dfs(nei, node, adjList);
        }
        adjList.put(node, new ArrayList<>());
    }
}
