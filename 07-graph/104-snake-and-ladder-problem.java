/**
 * Problem 104: Snake and Ladder Problem
 *
 * Given a board with snakes and ladders represented as mapping, find minimum dice throws to reach end.
 *
 * Approach:
 * 1. Model the board as graph where each cell connects to next six cells (dice).
 * 2. Use BFS to find shortest path, accounting for snakes/ladders using jumps array.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

import java.util.*;

public class SnakeAndLadderProblem {
    public int minDiceThrows(int[] moves) {
        int n = moves.length;
        boolean[] visited = new boolean[n];
        Deque<int[]> queue = new ArrayDeque<>(); // {cell, distance}
        queue.offer(new int[]{0, 0});
        visited[0] = true;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int cell = current[0];
            int dist = current[1];
            if (cell == n - 1) {
                return dist;
            }
            for (int dice = 1; dice <= 6 && cell + dice < n; dice++) {
                int nextCell = cell + dice;
                if (moves[nextCell] != -1) {
                    nextCell = moves[nextCell];
                }
                if (!visited[nextCell]) {
                    visited[nextCell] = true;
                    queue.offer(new int[]{nextCell, dist + 1});
                }
            }
        }
        return -1;
    }
}
