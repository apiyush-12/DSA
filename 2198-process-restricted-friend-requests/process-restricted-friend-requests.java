class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];
        // Step 1: Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] result = new boolean[requests.length];
        // Step 2: Process each friend request
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int pu = find(parent, u);
            int pv = find(parent, v);
            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }
            boolean valid = true;
            // Step 3: Check whether merging violates restrictions
            for (int[] restriction : restrictions) {
                int px = find(parent, restriction[0]);
                int py = find(parent, restriction[1]);

                // Restriction exists between the two groups
                if ((px == pu && py == pv) ||
                    (px == pv && py == pu)) {
                    valid = false;
                    break;
                }
            }
            // Step 4: Merge the groups if the request is valid
            if (valid) {
                if (size[pu] < size[pv]) {
                    int temp = pu;
                    pu = pv;
                    pv = temp;
                }
                parent[pv] = pu;
                size[pu] += size[pv];
                result[i] = true;
            }

        }
        return result;
    }
    // Find with Path Compression
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}