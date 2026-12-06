package P15678;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, D, height, base;
    static long maximum = Long.MIN_VALUE;
    static long[] tree, K;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());
        height = (int) Math.ceil(Math.log(N) / Math.log(2)) + 1;
        tree = new long[(1 << height) + 1];
        K = new long[N];
        base = 1 << (height - 1);

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            K[i] = Long.parseLong(st.nextToken());
    }

    private static void solve() {
        clearTree();
        update(0, K[0]);
        maximum = Math.max(maximum, K[0]);
        for (int i = 1; i < N; ++i) {
            long value = Math.max(K[i], max(Math.max(i - D, 0), i - 1) + K[i]);
            maximum = Math.max(maximum, value);
            update(i, value);
        }

        System.out.print(maximum);
    }

    private static void update(int index, long value) {
        index += base;
        tree[index] = value;
        do {
            index >>= 1;
            tree[index] = Math.max(tree[index << 1], tree[(index << 1) + 1]);
        } while (index > 1);
    }

    private static long max(int from, int to) {
        long ret = Long.MIN_VALUE;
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

    private static void clearTree() {
        Arrays.fill(tree, Long.MIN_VALUE);
    }
}
