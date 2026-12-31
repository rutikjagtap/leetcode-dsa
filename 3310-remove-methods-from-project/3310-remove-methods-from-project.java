import java.util.*;

class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        // 1. Build the directed graph
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] inv : invocations) {
            graph.get(inv[0]).add(inv[1]);
        }

        // 2. Mark all suspicious methods reachable from k using DFS
        boolean[] isSuspicious = new boolean[n];
        dfs(k, graph, isSuspicious);

        // 3. Check if any non-suspicious method calls a suspicious method
        for (int[] inv : invocations) {
            int caller = inv[0];
            int callee = inv[1];
            
            // If a safe method calls a suspicious method, we cannot remove anything
            if (!isSuspicious[caller] && isSuspicious[callee]) {
                List<Integer> allMethods = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    allMethods.add(i);
                }
                return allMethods;
            }
        }

        // 4. Otherwise, return all non-suspicious methods
        List<Integer> remaining = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!isSuspicious[i]) {
                remaining.add(i);
            }
        }
        return remaining;
    }

    private void dfs(int curr, List<List<Integer>> graph, boolean[] isSuspicious) {
        isSuspicious[curr] = true;
        for (int next : graph.get(curr)) {
            if (!isSuspicious[next]) {
                dfs(next, graph, isSuspicious);
            }
        }
    }
}
