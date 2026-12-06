package P1395;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final int UPDATE = 0, SUM = 1;

    static int N, M, height, START, END, query, from, to;
    static int[] tree, lazy;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        height = (int) Math.ceil(Math.log(N) / Math.log(2)) + 1;
        tree = new int[(1 << height) + 1];
        lazy = new int[(1 << height) + 1];
        START = 0;
        END = (1 << (height - 1)) - 1;
    }

    private static void solve() throws IOException {
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            from = Integer.parseInt(st.nextToken()) - 1;
            to = Integer.parseInt(st.nextToken()) - 1;
            switch (query) {
                case UPDATE:
                    update(1, START, END, from, to);
                    break;
                case SUM:
                    sb.append(sum(1, START, END, from, to)).append('\n');
                    break;
            }
        }
        System.out.print(sb);
    }

    private static void update(int index, int lb, int rb, int from, int to) {
        if (rb < from || to < lb) {
            return;
        } else if (from <= lb && rb <= to) {
            flip(index, lb, rb);
            return;
        }

        propagate(index, lb, rb);

        int mb = (lb + rb) >> 1;
        update(index << 1, lb, mb, from, to);
        update((index << 1) + 1,mb + 1, rb, from, to);
        tree[index] = tree[index << 1] + tree[(index << 1) + 1];
    }

    private static int sum(int index, int lb, int rb, int from, int to) {
        if (rb < from || to < lb) {
            return 0;
        } else if (from <= lb && rb <= to) {
            return tree[index];
        }

        propagate(index, lb, rb);

        int mb = (lb + rb) >> 1;
        return sum(index << 1, lb, mb, from, to)
                + sum((index << 1) + 1, mb + 1, rb, from, to);
    }

    private static void propagate(int index, int lb, int rb) {
        if (lazy[index] == 0)
            return;

        int mb = (lb + rb) >> 1;
        flip(index << 1, lb, mb);
        flip((index << 1) + 1, mb + 1, rb);
        lazy[index] = 0;
    }

    private static void flip(int index, int lb, int rb) {
        tree[index] = (rb - lb + 1) - tree[index];
        lazy[index] ^= 1;
    }
}
