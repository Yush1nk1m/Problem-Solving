package P17409;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final long MOD = 1_000_000_007L;

    static int N, K, base = 1;
    static int[] A;
    static long[][] trees;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        while (base <= N + 1)
            base <<= 1;
        base <<= 1;
        trees = new long[K + 1][base + 1];
        base >>= 1;

        A = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            A[i] = Integer.parseInt(st.nextToken());
    }

    private static void solve() {
        for (int i = 0; i < N; ++i) {
            update(1, A[i], 1);
            for (int k = 2; k <= K; ++k)
                update(k, A[i], sum(k - 1, 0, A[i] - 1));
        }
        System.out.print(sum(K, 0, N));
    }

    private static void update(int treeIndex, int index, long value) {
        long[] tree = trees[treeIndex];

        index += base;
        tree[index] += value;
        while (index > 1) {
            index >>= 1;
            tree[index] = (tree[index << 1] + tree[(index << 1) + 1]) % MOD;
        }
    }

    private static long sum(int treeIndex, int from, int to) {
        long[] tree = trees[treeIndex];
        long count = 0L;

        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1) {
                count += tree[from];
                count %= MOD;
            }
            from = (from + 1) >> 1;

            if ((to & 1) == 0) {
                count += tree[to];
                count %= MOD;
            }
            to = (to - 1) >> 1;
        }

        return count;
    }
}
