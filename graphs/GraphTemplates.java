package graphs;

import java.util.*;

public class GraphTemplates {

    // 1. Build Adjacency List (0-indexed nodes: 0 to n - 1)
    public List<List<Integer>> buildGraph(int n, int[][] edges, boolean isDirected) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            if (!isDirected) {
                adj.get(e[1]).add(e[0]);
            }
        }
        return adj;
    }

    // 2. Standard BFS (Shortest path in unweighted graphs + level-order traversal)
    public void bfs(int start, List<List<Integer>> adj, boolean[] visited) {
        Queue<Integer> q = new ArrayDeque<>();
        visited[start] = true;
        q.offer(start);

        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int next : adj.get(curr)) {
                if (!visited[next]) {
                    visited[next] = true; // Mark BEFORE offering to prevent duplicate entries
                    q.offer(next);
                }
            }
        }
    }

    // 3. Standard DFS (Recursive)
    public void dfs(int curr, List<List<Integer>> adj, boolean[] visited) {
        visited[curr] = true;
        for (int next : adj.get(curr)) {
            if (!visited[next]) {
                dfs(next, adj, visited);
            }
        }
    }
}