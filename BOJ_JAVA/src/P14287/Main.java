package P14287;

import java.io.*;
import java.util.*;

public class Main {

    static class Interval {
        int from, to;
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final int UPDATE = 1, SUM = 2;

    static int n, m, height, counter, START, END, query, node, weight;
    static List<Integer>[] graph;
    static Interval[] intervals;
    static int[] tree, lazy;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        height = (int) (Math.ceil(Math.log(n) / Math.log(2)) + 1);
        tree = new int[(1 << height) + 1];
        lazy = new int[(1 << height) + 1];
        START = 0;
        END = (1 << (height - 1)) - 1;

        graph = new List[n + 1];
        intervals = new Interval[n + 1];
        for (int i = 1; i <= n; ++i) {
            graph[i] = new ArrayList<>();
            intervals[i] = new Interval();
        }

        st = new StringTokenizer(br.readLine());
        st.nextToken();
        for (int child = 2; child <= n; ++child) {
            int parent = Integer.parseInt(st.nextToken());
            graph[parent].add(child);
        }

        counter = -1;
    }

    private static void solve() throws IOException {
        initializeIntervals(1);
        while (m-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            switch (query) {
                case UPDATE:
                    node = Integer.parseInt(st.nextToken());
                    weight = Integer.parseInt(st.nextToken());
                    update(1, START, END, intervals[node].from, intervals[node].from, weight);
                    break;
                case SUM:
                    node = Integer.parseInt(st.nextToken());
                    sb.append(sum(1, START, END, intervals[node].from, intervals[node].to)).append('\n');
                    break;
            }
        }
        System.out.print(sb);
    }

    private static void initializeIntervals(int root) {
        intervals[root].from = ++counter;

        for (int child : graph[root])
            initializeIntervals(child);

        intervals[root].to = counter;
    }

    private static void update(int index, int lb, int rb, int from, int to, int weight) {
        if (rb < from || to < lb)
            return;
        if (lazy[index] > 0)
            propagate(index, lb, rb);

        if (from <= lb && rb <= to) {   // it's trivial bounded range will be length: 1
            tree[index] += weight;
        } else {
            int mb = (lb + rb) >> 1;
            update(index << 1, lb, mb, from, to, weight);
            update((index << 1) + 1, mb + 1, rb, from, to, weight);
            tree[index] = tree[index << 1] + tree[(index << 1) + 1];
        }
    }

    private static int sum(int index, int lb, int rb, int from, int to) {
        if (rb < from || to < lb)
            return 0;
        if (lazy[index] > 0)
            propagate(index, lb, rb);

        if (from <= lb && rb <= to) {
            return tree[index];
        } else {
            int mb = (lb + rb) >> 1;
            return sum(index << 1, lb, mb, from, to)
                    + sum((index << 1) + 1, mb + 1, rb, from, to);
        }
    }

    private static void propagate(int index, int lb, int rb) {
        tree[index] += lazy[index] * (rb - lb + 1);
        if (lb != rb) {
            lazy[index << 1] += lazy[index];
            lazy[(index << 1) + 1] += lazy[index];
        }
        lazy[index] = 0;
    }
}
