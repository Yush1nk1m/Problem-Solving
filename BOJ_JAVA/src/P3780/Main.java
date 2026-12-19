package P3780;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final int MOD = 1_000;
    static final char FIND = 'E';
    static final char UNION = 'I';
    static final char TERMINATE = 'O';

    static int T, N, I, J;
    static char query;
    static int[] parent, distance;

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            initialize();
            solve();
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        parent = new int[N + 1];
        distance = new int[N + 1];
        for (int i = 1; i <= N; ++i)
            parent[i] = i;
    }

    private static void solve() throws IOException {
        while (true) {
            st = new StringTokenizer(br.readLine());
            query = st.nextToken().charAt(0);
            switch (query) {
                case FIND:
                    I = Integer.parseInt(st.nextToken());
                    find(I);
                    sb.append(Math.abs(distance[I])).append('\n');
                    break;
                case UNION:
                    I = Integer.parseInt(st.nextToken());
                    J = Integer.parseInt(st.nextToken());
                    union(I, J);
                    break;
                case TERMINATE:
                    return;
            }
        }
    }

    private static int find(int node) {
        if (parent[node] == node) return node;

        int root = find(parent[node]);
        distance[node] += distance[parent[node]];
        parent[node] = root;

        return root;
    }

    private static void union(int node1, int node2) {
        int root1 = find(node1);
        int root2 = find(node2);

        if (root1 == root2) return;

        parent[root1] = root2;
        distance[root1] = (distance[node2] - distance[node1] - (Math.abs(node2 - node1) % MOD));
    }
}
