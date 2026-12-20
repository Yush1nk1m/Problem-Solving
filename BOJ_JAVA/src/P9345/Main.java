package P9345;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final int CHANGE = 0, GET = 1, MIN = 0, MAX = 1;

    static int T, N, K, base, query, a, b;
    static int[][] trees;

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            initialize();
            solve();
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        base = 1;
        while (base <= N)
            base <<= 1;
        base <<= 1;
        trees = new int[2][base + 1];
        base >>= 1;

        for (int i = 0; i < N; ++i)
            trees[MIN][base + i] = trees[MAX][base + i] = i;
        for (int i = base - 1; i > 0; --i) {
            trees[MIN][i] = Math.min(trees[MIN][i << 1], trees[MIN][(i << 1) + 1]);
            trees[MAX][i] = Math.max(trees[MAX][i << 1], trees[MAX][(i << 1) + 1]);
        }
    }

    private static void solve() throws IOException {
        while (K-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            a = Integer.parseInt(st.nextToken());
            b = Integer.parseInt(st.nextToken());
            switch (query) {
                case CHANGE:
                    int prevA = get(a), prevB = get(b);
                    update(MIN, a, prevB);
                    update(MIN, b, prevA);
                    update(MAX, a, prevB);
                    update(MAX, b, prevA);
                    break;
                case GET:
                    sb.append(min(a, b) == a && max(a, b) == b ? "YES\n" : "NO\n");
            }
        }
    }

    private static void update(int treeIndex, int index, int value) {
        int[] tree = trees[treeIndex];
        index += base;

        tree[index] = value;
        while (index > 1) {
            index >>= 1;
            tree[index] = treeIndex == MIN
                    ? Math.min(tree[index << 1], tree[(index << 1) + 1])
                    : Math.max(tree[index << 1], tree[(index << 1) + 1]);
        }
    }

    private static int get(int index) {
        return trees[MIN][index + base];
    }

    private static int min(int from, int to) {
        int[] tree = trees[MIN];
        int ret = N;
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret = Math.min(ret, tree[from]);
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret = Math.min(ret, tree[to]);
            to = (to - 1) >> 1;
        }

        return ret;
    }

    private static int max(int from, int to) {
        int[] tree = trees[MAX];
        int ret = -1;
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret = Math.max(ret, tree[from]);
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret = Math.max(ret, tree[to]);
            to = (to - 1) >> 1;
        }

        return ret;
    }
}
