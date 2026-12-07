// ──────────────────────────────────────────────────
// Problem  : 2097. Valid Arrangement of Pairs
// Difficulty: Hard
// Tags     : Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph
// Link     : https://leetcode.com/problems/valid-arrangement-of-pairs/
// Runtime  : 155 ms (beats 78%)
// Memory   : 254548000 (beats 66%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degrees = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayDeque<>())
                 .addLast(end);

            degrees.put(start, degrees.getOrDefault(start, 0) + 1);
            degrees.put(end, degrees.getOrDefault(end, 0) - 1);
        }

        int start_node = pairs[0][0];

        for (int node : degrees.keySet()) {
            if (degrees.get(node) == 1) {
                start_node = node;
                break;
            }
        }

        int[][] ans = new int[pairs.length][2];
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(start_node);

        int index = pairs.length - 1;

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> neighbors = graph.get(node);

            if (neighbors != null && !neighbors.isEmpty()) {
                int next_node = neighbors.removeLast();
                stack.push(next_node);
            } else {
                stack.pop();

                if (!stack.isEmpty()) {
                    ans[index][0] = stack.peek();
                    ans[index][1] = node;
                    index--;
                }
            }
        }

        return ans;
    }
}