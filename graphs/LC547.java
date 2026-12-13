import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 547: Number of Provinces
 *
 * Approaches:
 * 1. Depth-First Search (DFS) - Recursive
 * 2. Breadth-First Search (BFS) - Iterative using ArrayDeque
 *
 * Time Complexity: O(n^2) — We traverse the n x n adjacency matrix.
 * Space Complexity: O(n) — For the visited array and recursion stack / queue.
 */
public class LC547 {

    // ==========================================
    // Approach 1: Depth-First Search (DFS)
    // ==========================================
    public int findCircleNumDFS(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                provinces++;
                dfs(i, isConnected, visited);
            }
        }

        return provinces;
    }

    private void dfs(int curr, int[][] isConnected, boolean[] visited) {
        visited[curr] = true;

        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[curr][j] == 1 && !visited[j]) {
                dfs(j, isConnected, visited);
            }
        }
    }

    // ==========================================
    // Approach 2: Breadth-First Search (BFS)
    // ==========================================
    public int findCircleNumBFS(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                provinces++;
                bfs(i, isConnected, visited);
            }
        }

        return provinces;
    }

    private void bfs(int start, int[][] isConnected, boolean[] visited) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();

            for (int j = 0; j < isConnected.length; j++) {
                if (isConnected[curr][j] == 1 && !visited[j]) {
                    visited[j] = true;
                    queue.offer(j);
                }
            }
        }
    }

    public static void main(String[] args) {
        LC547 solver = new LC547();

        int[][] testCase1 = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 1}
        };

        int[][] testCase2 = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };

        System.out.println("Test Case 1 (DFS): " + solver.findCircleNumDFS(testCase1)); // 2
        System.out.println("Test Case 1 (BFS): " + solver.findCircleNumBFS(testCase1)); // 2
        System.out.println("Test Case 2 (DFS): " + solver.findCircleNumDFS(testCase2)); // 3
        System.out.println("Test Case 2 (BFS): " + solver.findCircleNumBFS(testCase2)); // 3
    }
}