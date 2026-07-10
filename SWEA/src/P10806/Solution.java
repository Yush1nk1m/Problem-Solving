package P10806;

import java.io.*;
import java.util.*;

public class Solution {

    static class Node implements Comparable<Node> {
        long count, value;

        public Node(long count, long value) {
            this.count = count;
            this.value = value;
        }

        public int compareTo(Node other) {
            return Long.compare(count, other.count);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int T, N;
    static long K;
    static long[] numbers;
    static Set<Long> set = new HashSet<>();
    static PriorityQueue<Node> pq = new PriorityQueue<>();

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        for (int x = 1; x <= T; ++x) {
            initialize();
            solve(x);
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        set.clear();
        pq.clear();
        N = Integer.parseInt(br.readLine());
        numbers = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            numbers[i] = Long.parseLong(st.nextToken());
        K = Long.parseLong(br.readLine());
    }

    private static void solve(int x) {
        sb.append('#').append(x).append(' ');

        set.add(K);
        pq.offer(new Node(0L, K));
        while (!pq.isEmpty()) {
            Node node = pq.poll();
            if (node.value == 0L) {
                sb.append(node.count).append('\n');
                return;
            }

            for (long number : numbers)
                pq.offer(new Node(node.count + (node.value % number), node.value / number));
        }
    }
}
