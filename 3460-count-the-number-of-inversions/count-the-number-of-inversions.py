class Solution:
    def numberOfPermutations(self, n: int, requirements: list[list[int]]) -> int:
        mod = 10**9 + 7
        req = [-1] * n
        for end, cnt in requirements:
            req[end] = cnt

        if req[0] > 0:
            return 0
        req[0] = 0

        max_cnt = max(req)
        dp = [[0] * (max_cnt + 1) for _ in range(n)]
        dp[0][0] = 1

        for i in range(1, n):
            prefix = [0] * (max_cnt + 2)
            for j in range(max_cnt + 1):
                prefix[j + 1] = (prefix[j] + dp[i - 1][j]) % mod

            lo, hi = (req[i], req[i]) if req[i] != -1 else (0, max_cnt)
            for j in range(lo, hi + 1):
                left = max(0, j - i)
                dp[i][j] = (prefix[j + 1] - prefix[left]) % mod

        return dp[n - 1][req[n - 1]]