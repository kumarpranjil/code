from typing import List


class Solution:
    def minLights(self, lights: List[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        # 1. Record coverage ranges of existing bulbs
        for i, v in enumerate(lights):
            if v > 0:
                left = max(0, i - v)
                right = min(n - 1, i + v)
                diff[left] += 1
                diff[right + 1] -= 1

        # 2. Sweep coverage and count bulbs needed for dark segments
        coverage = 0
        dark_run = 0
        added = 0

        for i in range(n):
            coverage += diff[i]
            if coverage == 0:
                dark_run += 1
            else:
                if dark_run:
                    added += (dark_run + 2) // 3
                    dark_run = 0

        if dark_run:
            added += (dark_run + 2) // 3

        return added