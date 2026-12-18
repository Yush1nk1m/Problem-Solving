package P1025;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int[][] table;
    static int N, M, result = -1;
    static Set<Integer> set = new HashSet<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        table = new int[N][M];
        for (int r = 0; r < N; ++r) {
            String line = br.readLine();
            for (int c = 0; c < M; ++c)
                table[r][c] = line.charAt(c) - '0';
        }
        for (int i = 0; (int) Math.pow(i, 2) < 1_000_000_000; ++i)
            set.add((int) Math.pow(i, 2));
    }

    private static void solve() {
        for (int r = 0; r < N; ++r)
            for (int c = 0; c < M; ++c)
                for (int sr = -N; sr <= N; ++sr)
                    for (int sc = -M; sc <= M; ++sc)
                        check(r, c, sr, sc);
        System.out.println(result);
    }

    private static void check(int r, int c, int sr, int sc) {
        if (sr == 0 && sc == 0)
            return;

        int sum = 0;
        while (isValidPoint(r, c)) {
            sum *= 10;
            sum += table[r][c];
            r += sr;
            c += sc;
            if (set.contains(sum))
                result = Math.max(result, sum);
        }
    }

    private static boolean isValidPoint(int r, int c) {
        return 0 <= r && r < N && 0 <= c && c < M;
    }
}
