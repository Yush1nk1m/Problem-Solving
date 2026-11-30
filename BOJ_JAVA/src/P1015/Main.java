package P1015;

import java.io.*;
import java.util.*;

public class Main {

    static class Node implements Comparable<Node> {
        int index, value;

        public Node(int index, int value) {
            this.index = index;
            this.value = value;
        }

        public int compareTo(Node other) {
            if (value == other.value)
                Integer.compare(index, other.index);
            return Integer.compare(value, other.value);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int N;
    static Node[] unsorted, sorted;
    static Map<Node, Integer> map = new HashMap<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        unsorted = new Node[N];
        sorted = new Node[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            unsorted[i] = sorted[i] = new Node(i, Integer.parseInt(st.nextToken()));
    }

    private static void solve() {
        Arrays.sort(sorted);
        for (int i = 0; i < N; ++i)
            map.put(sorted[i], i);
        for (int i = 0; i < N; ++i)
            sb.append(map.get(unsorted[i])).append(' ');
        System.out.println(sb);
    }
}
