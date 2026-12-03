class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Step 2: Create adjacency lists and indegree arrays
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        // Step 3: Build item-level and group-level graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                // Add dependency between items
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                // Add dependency between groups only if groups differ
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        // Step 4: Topologically sort all items
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        // Check for item-level cycle
        if (itemOrder.size() != n) {
            return new int[0];
        }
        // Step 5: Topologically sort all groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);
        // Check for group-level cycle
        if (groupOrder.size() != m) {
            return new int[0];
        }
        // Step 6: Group items according to their topological order
        List<List<Integer>> groupedItems = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }
        // Step 7: Construct the final sorted result
        int[] result = new int[n];
        int index = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[index++] = item;
            }
        }
        return result;
    }


    // Kahn's Algorithm (BFS Topological Sort)
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();
        // Add all nodes having indegree 0
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        // Process nodes using BFS
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}