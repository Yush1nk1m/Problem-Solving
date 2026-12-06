package P12844;

import java.io.*;
import java.util.*;

public class Main {

    private static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st;
    private static StringBuilder sb = new StringBuilder();

    static final int UPDATE = 1, XOR = 2;

    static int N, M, height, START, END, query, from, to, value;
    static int[] tree, lazy;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        height = (int) Math.ceil(Math.log(N) / Math.log(2)) + 1;
        START = 0;
        END = (1 << (height - 1)) - 1;
        tree = new int[(1 << height) + 1];
        lazy = new int[(1 << height) + 1];

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; ++i)
            tree[END + i] = Integer.parseInt(st.nextToken());
        for (int i = END; i > 0; --i)
            tree[i] = tree[i << 1] ^ tree[(i << 1) + 1];

        M = Integer.parseInt(br.readLine());
    }

    private static void solve() throws IOException {
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            from = Integer.parseInt(st.nextToken());
            to = Integer.parseInt(st.nextToken());
            switch (query) {
                case UPDATE:
                    value = Integer.parseInt(st.nextToken());
                    update(1, START, END, from, to, value);
                    break;
                case XOR:
                    sb.append(xor(1, START, END, from, to)).append('\n');
                    break;
            }
        }
        System.out.print(sb);
    }

    private static void update(int index, int lb, int rb, int from, int to, int value) {
        if (rb < from || to < lb) {
            return;
        } else if (from <= lb && rb <= to) {
            lazy[index] ^= value;
            return;
        }

        propagate(index, lb, rb);

        int mb = (lb + rb) >> 1;
        update(index << 1, lb, mb, from, to, value);
        update((index << 1) + 1, mb + 1, rb, from, to, value);
        tree[index] =
                (tree[index << 1] ^ (((mb - lb + 1) & 1) == 1 ? lazy[index << 1] : 0)) ^
                        (tree[(index << 1) + 1] ^ (((rb - mb) & 1) == 1 ? lazy[(index << 1) + 1] : 0));
    }

    private static int xor(int index, int lb, int rb, int from, int to) {
        if (rb < from || to < lb) {
            return 0;
        } else if (from <= lb && rb <= to) {
            return tree[index] ^ ((((rb - lb + 1) & 1) == 1) ? lazy[index] : 0);
        }

        propagate(index, lb, rb);

        int mb = (lb + rb) >> 1;
        return xor(index << 1, lb, mb, from, to) ^ xor((index << 1) + 1, mb + 1, rb, from, to);
    }

    private static void propagate(int index, int lb, int rb) {
        tree[index] ^= ((rb - lb + 1) & 1) == 1 ? lazy[index] : 0;
        if (lb != rb) {
            lazy[index << 1] ^= lazy[index];
            lazy[(index << 1) + 1] ^= lazy[index];
        }
        lazy[index] = 0;
    }
}
