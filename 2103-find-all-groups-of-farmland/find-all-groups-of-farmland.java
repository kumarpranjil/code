import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Skip forested cells or cells that are already inside a farmland rectangle
                if (land[r][c] == 0
                        || (r > 0 && land[r - 1][c] == 1)
                        || (c > 0 && land[r][c - 1] == 1)) {
                    continue;
                }

                // (r, c) is the top-left corner; find bottom-right (r2, c2)
                int r2 = r;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }

                int c2 = c;
                while (c2 + 1 < n && land[r2][c2 + 1] == 1) {
                    c2++;
                }

                result.add(new int[]{r, c, r2, c2});
            }
        }

        return result.toArray(new int[0][]);
    }
}