package P15648;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int MODULAR = 0, ABSOLUTE = 1, SIZE = 500_000;

    static int N, k, d;
    static int[] S, base = new int[2];
    static int[][] trees = new int[2][];

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());

        base[MODULAR] = base[ABSOLUTE] = 1;
        while (base[MODULAR] <= k)
            base[MODULAR] <<= 1;
        base[MODULAR] <<= 1;
        while (base[ABSOLUTE] <= SIZE + 1)
            base[ABSOLUTE] <<= 1;
        base[ABSOLUTE] <<= 1;
        trees[MODULAR] = new int[base[MODULAR] + 1];
        trees[ABSOLUTE] = new int[base[ABSOLUTE] + 1];
        base[MODULAR] >>= 1;
        base[ABSOLUTE] >>= 1;

        S = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            S[i] = Integer.parseInt(st.nextToken());
    }

    private static void solve() {
        int result = 0;
        for (int value : S) {
            int length = Math.max(
                    max(MODULAR, value % k, value % k),
                    max(ABSOLUTE, Math.max(0, value - d), Math.min(SIZE, value + d))
            ) + 1;
            result = Math.max(result, length);
            update(MODULAR, value % k, length);
            update(ABSOLUTE, value, length);
        }
        System.out.print(result);
    }

    private static void update(int type, int index, int value) {
        int[] tree = trees[type];
        index += base[type];

        tree[index] = Math.max(tree[index], value);
        do {
            index >>= 1;
            tree[index] = Math.max(tree[index << 1], tree[(index << 1) + 1]);
        } while (index >= 1);
    }

    private static int max(int type, int from, int to) {
        int ret = 0;
        int[] tree = trees[type];
        from += base[type];
        to += base[type];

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
