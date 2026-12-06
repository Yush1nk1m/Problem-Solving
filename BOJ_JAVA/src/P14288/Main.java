package P14288;

import java.io.*;
import java.util.*;

public class Main {

    static class Interval {
        int from, to;
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int n, m, height, START, END, pointer, query, node, weight;
    static int[] upTree, upLazy, downTree, downLazy;
    static boolean downwards = true;
    static List<Integer>[] graph;
    static Interval[] intervals;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        height = (int) Math.ceil(Math.log(n) / Math.log(2)) + 1;
        upTree = new int[(1 << height) + 1];
        upLazy = new int[(1 << height) + 1];
        downTree = new int[(1 << height) + 1];
        downLazy = new int[(1 << height) + 1];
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

        pointer = -1;
        initializeIntervals(1);
    }

    private static void initializeIntervals(int root) {
        intervals[root].from = ++pointer;

        for (int child : graph[root])
            initializeIntervals(child);

        intervals[root].to = pointer;
    }

    private static void solve() throws IOException {
        while (m-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            switch (query) {
                case 1:
                    node = Integer.parseInt(st.nextToken());
                    weight = Integer.parseInt(st.nextToken());
                    if (downwards)
                        update(downTree, downLazy, 1, START, END, intervals[node].from, intervals[node].to, weight);
                    else
                        update(upTree, upLazy, 1, START, END, intervals[node].from, intervals[node].from, weight);
                    break;
                case 2:
                    node = Integer.parseInt(st.nextToken());
                    int value = sum(downTree, downLazy, 1, START, END, intervals[node].from, intervals[node].from)
                            + sum(upTree, upLazy, 1, START, END, intervals[node].from, intervals[node].to);
                    sb.append(value).append('\n');
                    break;
                case 3:
                    downwards = !downwards;
                    break;
            }
        }
        System.out.print(sb);
    }

    private static void update(int[] tree, int[] lazy, int index, int lb, int rb, int from, int to, int weight) {
        if (rb < from || to < lb) {
            return;
        } else if (lb == rb) {
            tree[index] += weight;
            return;
        } else if (from <= lb && rb <= to) {
            lazy[index] += weight;
            return;
        }

        if (lazy[index] > 0)
            propagate(tree, lazy, index, lb, rb);

        int mb = (lb + rb) >> 1;
        update(tree, lazy, index << 1, lb, mb, from, to, weight);
        update(tree, lazy, (index << 1) + 1, mb + 1, rb, from, to, weight);
        tree[index] = tree[index << 1] + tree[(index << 1) + 1];
    }

    private static int sum(int[] tree, int[] lazy, int index, int lb, int rb, int from, int to) {
        if (rb < from || to < lb) {
            return 0;
        } else if (from <= lb && rb <= to) {
            return tree[index] + lazy[index] * (rb - lb + 1);
        }

        if (lazy[index] > 0)
            propagate(tree, lazy, index, lb, rb);

        int mb = (lb + rb) >> 1;
        return sum(tree, lazy, index << 1, lb, mb, from, to)
                + sum(tree, lazy, (index << 1) + 1, mb + 1, rb, from, to);
    }

    private static void propagate(int[] tree, int[] lazy, int index, int lb, int rb) {
        tree[index] += lazy[index] * (rb - lb + 1);
        if (lb != rb) {
            lazy[index << 1] += lazy[index];
            lazy[(index << 1) + 1] += lazy[index];
        }
        lazy[index] = 0;
    }
}
