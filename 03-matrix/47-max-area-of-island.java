/**
 * Problem 47: Max Area of Island
 *
 * Given a 2D grid of 0s and 1s, return the size of the largest island (contiguous 1s)
 * where connections are vertical or horizontal.
 *
 * Approach:
 * 1. Traverse every cell and run DFS for each unvisited land cell.
 * 2. During DFS, count the area by exploring neighboring cells and marking them visited.
 * 3. Track the maximum area encountered.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n) recursion stack in worst case.
 */

public class MaxAreaOfIsland {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int maxArea = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, i, j));
                }
            }
        }
        return maxArea;
    }

    private int dfs(int[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] != 1) {
            return 0;
        }

        grid[row][col] = 0;
        int area = 1;
        for (int[] dir : DIRECTIONS) {
            area += dfs(grid, row + dir[0], col + dir[1]);
        }
        return area;
    }

    public static void main(String[] args) {
        MaxAreaOfIsland solution = new MaxAreaOfIsland();
        int[][] grid = {
            {0, 0, 1, 0, 0},
            {0, 1, 1, 1, 0},
            {0, 0, 1, 0, 0},
            {0, 1, 0, 0, 0}
        };
        System.out.println(solution.maxAreaOfIsland(grid)); // 5
    }
}
