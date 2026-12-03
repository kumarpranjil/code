import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give ungrouped items (-1) their own unique group IDs starting at m
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Build item graph (intra-group) and group graph (inter-group)
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        List<List<Integer>> groupItems = new ArrayList<>(totalGroups);

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[totalGroups];

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                int prevGroup = group[prev];
                if (prevGroup == currGroup) {
                    itemGraph.get(prev).add(curr);
                    itemInDegree[curr]++;
                } else {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Sort groups first
        List<Integer> allGroups = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            allGroups.add(g);
        }
        List<Integer> sortedGroups = topoSort(allGroups, groupGraph, groupInDegree);
        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // 4. Sort items within each group and assemble the final order
        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> members = groupItems.get(g);
            List<Integer> sortedMembers = topoSort(members, itemGraph, itemInDegree);
            if (sortedMembers.size() != members.size()) {
                return new int[0];
            }
            for (int item : sortedMembers) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Integer> nodes, List<List<Integer>> graph, int[] inDegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int node : nodes) {
            if (inDegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>(nodes.size());
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}