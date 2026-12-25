# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        if head is None or head.next is None:
            return True

        # 1. Locate the middle / start of the second half
        slow: Optional[ListNode] = head
        fast: Optional[ListNode] = head
        while fast is not None and fast.next is not None:
            slow = slow.next  # type: ignore[union-attr]
            fast = fast.next.next

        # 2. Reverse the second half in place
        second_half = self._reverse(slow)
        restored_second_half = second_half

        # 3. Compare first half and reversed second half
        first_half: Optional[ListNode] = head
        is_pal = True
        while second_half is not None:
            if first_half is None or first_half.val != second_half.val:
                is_pal = False
                break
            first_half = first_half.next
            second_half = second_half.next

        # 4. Restore the original list structure
        self._reverse(restored_second_half)
        return is_pal

    @staticmethod
    def _reverse(head: Optional[ListNode]) -> Optional[ListNode]:
        prev: Optional[ListNode] = None
        curr = head
        while curr is not None:
            nxt = curr.next
            curr.next = prev
            prev = curr
            curr = nxt
        return prev