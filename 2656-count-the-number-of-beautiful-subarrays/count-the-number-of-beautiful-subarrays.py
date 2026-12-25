class Solution:
    def beautifulSubarrays(self, nums: list[int]) -> int:
        freq: dict[int, int] = {0: 1}
        prefix_xor = 0
        ans = 0

        for num in nums:
            prefix_xor ^= num
            ans += freq.get(prefix_xor, 0)
            freq[prefix_xor] = freq.get(prefix_xor, 0) + 1

        return ans