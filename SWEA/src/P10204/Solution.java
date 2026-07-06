package P10204;

import java.io.*;
import java.util.*;

public class Solution {

    static class Node implements Comparable<Node> {
        long a, b;

        public Node(long a, long b) {
            this.a = a;
            this.b = b;
        }

        public int compareTo(Node other) {
            return Long.compare(other.a + other.b, a + b);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int T, n;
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
        pq.clear();
        n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; ++i) {
            st = new StringTokenizer(br.readLine());
            pq.offer(new Node(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken())));
        }
    }

    private static void solve(int x) {
        sb.append('#').append(x).append(' ');

        int turn = 0;
        long[] satisfaction = new long[2];
        while (n-- > 0) {
            Node curr = pq.poll();
            satisfaction[turn] += turn == 0 ? curr.a : curr.b;
            turn = 1 - turn;
        }

        sb.append((satisfaction[0] - satisfaction[1])).append('\n');
    }
}
