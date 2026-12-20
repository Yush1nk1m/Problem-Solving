package P2104;

import java.io.*;
import java.util.*;

public class Main {

    static class Node {

        int index;
        long value;

        public Node(int index, long value) {
            this.index = index;
            this.value = value;
        }

        public static Node min(Node a, Node b) {
            if (a == null) return b;
            if (b == null) return a;
            if (a.value == b.value)
                return a.index < b.index ? a : b;
            return a.value < b.value ? a : b;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final long NONE = -1L;

    static int N, base;
    static long[] sumTree;
    static Node[] minTree;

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
        sumTree = new long[base + 1];
        minTree = new Node[base + 1];
        base >>= 1;

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; ++i) {
            long value = Long.parseLong(st.nextToken());
            sumTree[base + i] = value;
            minTree[base + i] = new Node(i, value);
        }

        for (int i = base - 1; i > 0; --i) {
            sumTree[i] = sumTree[i << 1] + sumTree[(i << 1) + 1];
            minTree[i] = Node.min(minTree[i << 1], minTree[(i << 1) + 1]);
        }
    }

    private static void solve() {
        System.out.print(getMaxScore(0, N - 1));
    }

    private static long getMaxScore(int from, int to) {
        if (from > to)
            return NONE;

        Node minNode = min(from, to);
        return Math.max(
                sum(from, to) * minNode.value,
                Math.max(
                        getMaxScore(from, minNode.index - 1),
                        getMaxScore(minNode.index + 1, to)
                )
        );
    }

    private static long sum(int from, int to) {
        long ret = 0;
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret += sumTree[from];
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret += sumTree[to];
            to = (to - 1) >> 1;
        }

        return ret;
    }

    private static Node min(int from, int to) {
        Node ret = null;
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret = Node.min(ret, minTree[from]);
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret = Node.min(ret, minTree[to]);
            to = (to - 1) >> 1;
        }

        return ret;
    }
}
