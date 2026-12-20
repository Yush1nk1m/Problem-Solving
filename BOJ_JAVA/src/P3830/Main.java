package P3830;

import java.io.*;
import java.util.*;

public class Main {

    static class Node {
        int index;
        long value;

        public Node(int index, long value) {
            this.index = index;
            this.value = value;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final char UNION = '!', FIND = '?';

    static int N, M, a, b;
    static long w;
    static char query;
    static int[] parent;
    static long[] weight;

    public static void main(String[] args) throws IOException {
        while (true) {
            if (!initialize()) break;
            solve();
        }
        System.out.print(sb);
    }

    private static boolean initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        if ((N = Integer.parseInt(st.nextToken())) != 0 && (M = Integer.parseInt(st.nextToken())) != 0) {
            parent = new int[N + 1];
            for (int i = 1; i <= N; ++i)
                parent[i] = i;
            weight = new long[N + 1];
            return true;
        } else return false;
    }

    private static void solve() throws IOException {
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = st.nextToken().charAt(0);
            a = Integer.parseInt(st.nextToken());
            b = Integer.parseInt(st.nextToken());
            switch (query) {
                case UNION:
                    w = Long.parseLong(st.nextToken());
                    if (find(a) != find(b))
                        union(a, b, w);
                    break;
                case FIND:
                    sb.append(find(a) == find(b) ? weight[b] - weight[a] : "UNKNOWN").append('\n');
                    break;
            }
        }
    }

    private static int find(int node) {
        if (node == parent[node])
            return node;

        int root = find(parent[node]);
        weight[node] += weight[parent[node]];
        return parent[node] = root;
    }

    private static void union(int a, int b, long w) {
        int ra = find(a), rb = find(b);
        parent[ra] = rb;
        weight[ra] = weight[b] - weight[a] - w;
    }
}
