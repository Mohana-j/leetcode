
class Solution {

    int find(int node, int[] parent) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node], parent);
    }

    void union(int u, int v, int[] parent, int[] rank) {

        int pu = find(u, parent);
        int pv = find(v, parent);

        if (pu == pv) return;

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public int makeConnected(int n, int[][] connections) {

        if (connections.length < n - 1) {
            return -1;
        }

        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int components = n;

        for (int[] edge : connections) {

            int pu = find(edge[0], parent);
            int pv = find(edge[1], parent);

            if (pu != pv) {
                union(pu, pv, parent, rank);
                components--;
            }
        }

        return components - 1;
    }
}
