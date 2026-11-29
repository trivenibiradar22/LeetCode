class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            for (int[] restriction : restrictions) {
                int x = restriction[0];
                int y = restriction[1];

                int px = find(x);
                int py = find(y);

                if ((px == pu && py == pv) ||
                    (px == pv && py == pu)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[pv] = pu;
                result[i] = true;
            }
        }

        return result;
    }
}