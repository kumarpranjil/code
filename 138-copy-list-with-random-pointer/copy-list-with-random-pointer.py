"""
# Definition for a Node.
class Node:
    def __init__(self, x: int, next: 'Node' = None, random: 'Node' = None):
        self.val = int(x)
        self.next = next
        self.random = random
"""


class Solution:
    def copyRandomList(self, head: "Optional[Node]") -> "Optional[Node]":
        if head is None:
            return None

        copies: dict[Node, Node] = {}
        curr: Optional[Node] = head

        while curr is not None:
            copies[curr] = Node(curr.val)
            curr = curr.next

        curr = head
        while curr is not None:
            clone = copies[curr]
            clone.next = copies.get(curr.next) if curr.next is not None else None
            clone.random = copies.get(curr.random) if curr.random is not None else None
            curr = curr.next

        return copies[head]