package P7578;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, maxValue, base;
    static int[] A, map;
    static long[] tree;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        base = 1;
        while (base <= N)
            base <<= 1;
        base <<= 1;
        tree = new long[base + 1];
        base >>= 1;

        A = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i) {
            A[i] = Integer.parseInt(st.nextToken());
            maxValue = Math.max(maxValue, A[i]);
        }

        map = new int[maxValue + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            map[Integer.parseInt(st.nextToken())] = i;

        for (int i = 0; i < N; ++i)
            A[i] = map[A[i]];
    }

    private static void solve() {
        long count = 0L;
        update(A[0]);
        for (int i = 1; i < N; ++i) {
            count += sum(A[i], N - 1);
            update(A[i]);
        }
        System.out.print(count);
    }

    private static void update(int index) {
        index += base;
        tree[index] = 1L;
        while (index > 1) {
            index >>= 1;
            tree[index] = tree[index << 1] + tree[(index << 1) + 1];
        }
    }

    private static long sum(int from, int to) {
        long ret = 0;
        from += base;
        to += base;
        while (from <= to) {
            if ((from & 1) == 1)
                ret += tree[from];
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret += tree[to];
            to = (to - 1) >> 1;
        }
        return ret;
    }
}
