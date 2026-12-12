/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Integer, Node> adjList = new HashMap<>();
    public Node cloneGraph(Node node) {
        dfs(node);
        return adjList.get(1);
    }
    public void dfs(Node node){
        if(node == null || adjList.containsKey(node.val)){
            return;
        }
        adjList.put(node.val, new Node(node.val));
        for(Node nei : node.neighbors){
            dfs(nei);
            adjList.get(node.val).neighbors.add(adjList.get(nei.val));
        }

    }
}