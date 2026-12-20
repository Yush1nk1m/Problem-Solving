package P5977;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, K;
    static long[] sum, cache;
    static Deque<Integer> deque = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        sum = new long[N + 1];
        cache = new long[N + 1];

        for (int i = 1; i <= N; ++i) {
            sum[i] = Long.parseLong(br.readLine());
            sum[i] += sum[i - 1];
        }
    }

    private static void solve() {
        for (int i = 1; i <= K; ++i) {
            cache[i] = sum[i];
            while (!deque.isEmpty() && deque.peekFirst() < i - K)
                deque.pollFirst();
            while (!deque.isEmpty() && sumWithoutIndex(deque.peekLast()) <= sumWithoutIndex(i))
                deque.pollLast();
            deque.offerLast(i);
        }

        for (int i = K + 1; i <= N; ++i) {
            while (!deque.isEmpty() && deque.peekFirst() < i - K)
                deque.pollFirst();
            while (!deque.isEmpty() && sumWithoutIndex(deque.peekLast()) <= sumWithoutIndex(i))
                deque.pollLast();
            deque.offerLast(i);
            cache[i] = Math.max(cache[i], sum[i] + sumWithoutIndex(deque.peekFirst()));
        }

        System.out.print(cache[N]);
    }

    private static long sumWithoutIndex(int index) {
        return cache[index - 1] - sum[index];
    }
}
