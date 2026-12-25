class Solution:
    def setZeroes(self, matrix: list[list[int]]) -> None:
        if not matrix or not matrix[0]:
            return

        rows, cols = len(matrix), len(matrix[0])
        first_col_has_zero = any(matrix[r][0] == 0 for r in range(rows))
        first_row_has_zero = any(matrix[0][c] == 0 for c in range(cols))

        # Mark zeroes on the first row and first column
        for r in range(1, rows):
            for c in range(1, cols):
                if matrix[r][c] == 0:
                    matrix[r][0] = 0
                    matrix[0][c] = 0

        # Zero out cells based on markers
        for r in range(1, rows):
            for c in range(1, cols):
                if matrix[r][0] == 0 or matrix[0][c] == 0:
                    matrix[r][c] = 0

        # Zero out the first row / first column if they originally contained 0
        if first_row_has_zero:
            for c in range(cols):
                matrix[0][c] = 0

        if first_col_has_zero:
            for r in range(rows):
                matrix[r][0] = 0