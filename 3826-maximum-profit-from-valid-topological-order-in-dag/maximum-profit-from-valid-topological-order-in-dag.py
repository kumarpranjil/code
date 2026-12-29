class Solution:
    def maxProfit(self, n: int, edges: list[list[int]], score: list[int]) -> int:
        prereq = [0] * n
        for u, v in edges:
            prereq[v] |= 1 << u

        full_mask = (1 << n) - 1
        dp = [-1] * (1 << n)
        dp[0] = 0

        for mask in range(full_mask):
            cur = dp[mask]
            if cur == -1:
                continue
            pos = mask.bit_count() + 1
            for i in range(n):
                bit = 1 << i
                if (mask & bit) == 0 and (mask & prereq[i]) == prereq[i]:
                    nxt = mask | bit
                    candidate = cur + score[i] * pos
                    if candidate > dp[nxt]:
                        dp[nxt] = candidate

        return dp[full_mask]