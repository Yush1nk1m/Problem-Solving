package P28324;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N;
    static long[] limit;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        limit = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            limit[i] = Long.parseLong(st.nextToken());
    }

    private static void solve() {
        long speed = 0L, total = 0L;
        for (int i = N - 1; i >= 0; --i) {
            speed = Math.min(speed + 1, limit[i]);
            total += speed;
        }
        System.out.print(total);
    }
}
