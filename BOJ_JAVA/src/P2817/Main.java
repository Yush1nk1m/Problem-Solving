package P2817;

import java.io.*;
import java.util.*;

public class Main {

    static class Node implements Comparable<Node> {

        char id;
        double value;

        public Node(char id, double value) {
            this.id = id;
            this.value = value;
        }

        public int compareTo(Node other) {
            return Double.compare(other.value, value);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static long[] count = new long[26];
    static boolean[] isValid = new boolean[26];
    static long X, N;
    static List<Node> list = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        X = Long.parseLong(br.readLine());
        N = Long.parseLong(br.readLine());
        for (int i = 0; i < N; ++i) {
            st = new StringTokenizer(br.readLine());
            count[st.nextToken().charAt(0) - 'A'] += Long.parseLong(st.nextToken());
        }
    }

    private static void solve() {
        for (int i = 0; i < 26; ++i) {
            if (count[i] >= (double) X * 0.05) {
                isValid[i] = true;
                for (double j = 1.0; j <= 14.0; j += 1.0)
                    list.add(new Node((char) ('A' + i), (double) count[i] / j));
            }
            count[i] = 0;
        }
        Collections.sort(list);
        for (int i = 0; i < 14; ++i)
            ++count[list.get(i).id - 'A'];
        for (int i = 0; i < 26; ++i)
            if (isValid[i])
                sb.append((char) ('A' + i)).append(' ').append(count[i]).append('\n');
        System.out.println(sb);
    }
}
