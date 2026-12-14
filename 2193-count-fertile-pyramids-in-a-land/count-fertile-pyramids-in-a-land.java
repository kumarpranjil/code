class Solution {
    public int countPyramids(int[][] grid) {
        return countDirection(grid, true) + countDirection(grid, false);
    }

    private int countDirection(int[][] grid, boolean regular) {
        int m = grid.length;
        int n = grid[0].length;
        int[] prev = new int[n];
        int count = 0;

        int start = regular ? m - 1 : 0;
        int end = regular ? -1 : m;
        int step = regular ? -1 : 1;

        for (int r = start; r != end; r += step) {
            int[] curr = new int[n];
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    curr[c] = 0;
                } else if (c == 0 || c == n - 1) {
                    curr[c] = 1;
                } else {
                    int minAdjacent = Math.min(prev[c - 1], Math.min(prev[c], prev[c + 1]));
                    curr[c] = 1 + minAdjacent;
                }
                if (curr[c] > 1) {
                    count += curr[c] - 1;
                }
            }
            prev = curr;
        }

        return count;
    }
}