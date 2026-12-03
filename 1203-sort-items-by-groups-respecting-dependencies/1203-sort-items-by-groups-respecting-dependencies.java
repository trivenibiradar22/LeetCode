import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < nextGroupId; i++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[nextGroupId];

        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                int fromGroup = group[prev];
                if (fromGroup != toGroup) {
                    groupGraph.get(fromGroup).add(toGroup);
                    groupIndegree[toGroup]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, nextGroupId);
        if (groupOrder.size() != nextGroupId) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> list = itemsByGroup.get(g);
            if (list != null) {
                for (int item : list) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}