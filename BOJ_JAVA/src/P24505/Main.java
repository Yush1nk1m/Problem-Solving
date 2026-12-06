package P24505;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int MOD = 1_000_000_007;

    static int N, height, base;
    static int[] A;
    static int[][] trees = new int[11][];

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        A = new int[N];
        height = (int) Math.ceil(Math.log(N + 1) / Math.log(2)) + 1;
        for (int i = 0; i < 11; ++i)
            trees[i] = new int[(1 << height) + 1];
        base = 1 << (height - 1);

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            A[i] = Integer.parseInt(st.nextToken());
    }

    private static void solve() {
        for (int i = 0; i < N; ++i)
            for (int k = 0; k < 11; ++k)
                update(k, A[i], k == 0 ? 1 : sum(k - 1, 0, A[i] - 1) % MOD);
        System.out.print(sum(10, 0, N) % MOD);
    }

    private static void update(int treeIndex, int index, int value) {
        int[] tree = trees[treeIndex];

        index += base;
        tree[index] += value;
        tree[index] %= MOD;
        do {
            index >>= 1;
            tree[index] = ((tree[index << 1] % MOD) + (tree[(index << 1) + 1] % MOD)) % MOD;
        } while (index > 1);
    }

    private static int sum(int treeIndex, int from, int to) {
        int[] tree = trees[treeIndex];
        int ret = 0;

        from += base;
        to += base;
        while (from <= to) {
            if ((from & 1) == 1) {
                ret += tree[from];
                ret %= MOD;
            }
            from = (from + 1) >> 1;
            if ((to & 1) == 0) {
                ret += tree[to];
                ret %= MOD;
            }
            to = (to - 1) >> 1;
        }

        return ret;
    }
}
