package P17408;

import java.io.*;
import java.util.*;

public class Main {

    static class Node {

        int index, value;

        public Node(int index, int value) {
            this.index = index;
            this.value = value;
        }

        public static Node max(Node a, Node b) {
            if (a == null) return b;
            if (b == null) return a;
            if (a.value == b.value) return a.index < b.index ? a : b;
            return a.value > b.value ? a : b;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final int CHANGE = 1, MAX = 2, NONE = -1;

    static int N, M, base, query, p1, p2;
    static Node[] tree;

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
        tree = new Node[base + 1];
        base >>= 1;

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            tree[base + i] = new Node(i, Integer.parseInt(st.nextToken()));
        for (int i = base - 1; i > 0; --i)
            tree[i] = Node.max(tree[i << 1], tree[(i << 1) + 1]);

        M = Integer.parseInt(br.readLine());
    }

    private static void solve() throws IOException {
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            query = Integer.parseInt(st.nextToken());
            p1 = Integer.parseInt(st.nextToken());
            p2 = Integer.parseInt(st.nextToken());

            switch (query) {
                case CHANGE:
                    --p1;
                    update(p1, p2);
                    break;
                case MAX:
                    --p1;
                    --p2;
                    sb.append(sumMax(p1, p2)).append('\n');
                    break;
            }
        }
        System.out.print(sb);
    }

    private static void update(int index, int value) {
        index += base;
        tree[index].value = value;
        while (index > 1) {
            index >>= 1;
            tree[index] = Node.max(tree[index << 1], tree[(index << 1) + 1]);
        }
    }

    private static Node max(int from, int to) {
        if (from > to)
            return new Node(NONE, NONE);

        Node ret = null;
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret = Node.max(ret, tree[from]);
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret = Node.max(ret, tree[to]);
            to = (to - 1) >> 1;
        }

        return ret;
    }

    private static int sumMax(int from, int to) {
        Node max1 = max(from, to);
        Node max2 = Node.max(max(from, max1.index - 1), max(max1.index + 1, to));
        return max1.value + max2.value;
    }
}
