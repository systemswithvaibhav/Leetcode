import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to items with group[i] == -1
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Initialize adjacency lists and indegree arrays for items and groups
        List<List<Integer>> itemAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<>());
        int[] itemIndegree = new int[n];

        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) groupAdj.add(new ArrayList<>());
        int[] groupIndegree = new int[totalGroups];

        // 3. Build both graphs from beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupAdj.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Topological sort on groups and on items
        List<Integer> groupOrder = topoSort(groupAdj, groupIndegree, totalGroups);
        if (groupOrder.isEmpty()) return new int[0];

        List<Integer> itemOrder = topoSort(itemAdj, itemIndegree, n);
        if (itemOrder.isEmpty()) return new int[0];

        // 5. Group the topologically sorted items by their group ID
        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) groupedItems.add(new ArrayList<>());
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // 6. Flatten in the valid group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : groupedItems.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree, int count) {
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

            for (int next : adj.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : new ArrayList<>();
    }
}