"""
# Definition for a Node.
class Node:
    def __init__(self, val, prev, next, child):
        self.val = val
        self.prev = prev
        self.next = next
        self.child = child
"""


class Solution:
    def flatten(self, head: "Optional[Node]") -> "Optional[Node]":
        def dfs(node: "Optional[Node]") -> "Optional[Node]":
            curr = node
            last: "Optional[Node]" = None

            while curr is not None:
                next_node = curr.next
                if curr.child is not None:
                    child_head = curr.child
                    child_tail = dfs(child_head)

                    curr.next = child_head
                    child_head.prev = curr
                    curr.child = None

                    if child_tail is not None:
                        if next_node is not None:
                            child_tail.next = next_node
                            next_node.prev = child_tail
                        last = child_tail
                else:
                    last = curr

                curr = next_node

            return last

        dfs(head)
        return head