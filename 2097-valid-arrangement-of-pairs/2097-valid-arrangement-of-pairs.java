import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outMinusIn = new HashMap<>();

        // 1. Build directed graph and track (outDegree - inDegree) for each node
        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            outMinusIn.put(u, outMinusIn.getOrDefault(u, 0) + 1);
            outMinusIn.put(v, outMinusIn.getOrDefault(v, 0) - 1);
        }

        // 2. Find the Eulerian path start node (outDegree - inDegree == 1), fallback to pairs[0][0]
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outMinusIn.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Iterative Hierholzer's Algorithm to build the path in reverse
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reconstruct pairs from the reversed path
        int n = pairs.length;
        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i][0] = path.get(path.size() - 1 - i);
            result[i][1] = path.get(path.size() - 2 - i);
        }

        return result;
    }
}