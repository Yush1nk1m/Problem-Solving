package P1030;

import java.io.*;
import java.util.*;

public class Main {

    static final int WHITE = 0;
    static final int BLACK = 1;
    static final int NONE = -1;

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int s, N, K, R1, R2, C1, C2, lb, ub;
    static int[][] table;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        s = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        R1 = Integer.parseInt(st.nextToken());
        R2 = Integer.parseInt(st.nextToken());
        C1 = Integer.parseInt(st.nextToken());
        C2 = Integer.parseInt(st.nextToken());
        lb = (N - K) >> 1;
        ub = N - ((N - K) >> 1) - 1;
        table = new int[R2 - R1 + 1][C2 - C1 + 1];
    }

    private static void solve() {
        color(0, 0, (int) Math.pow(N, s), (int) Math.pow(N, s), WHITE, s);

        for (int r = 0; r < table.length; ++r) {
            for (int c = 0; c < table[0].length; ++c)
                sb.append(table[r][c]);
            sb.append('\n');
        }
        System.out.println(sb);
    }

    private static void color(int r1, int c1, int r2, int c2, int type, int depth) {
        if (R2 < r1 || r2 <= R1 || C2 < c1 || c2 <= C1 || depth == 0)
            return;
        else if (type == BLACK) {
            for (int r = Math.max(r1, R1); r < Math.min(R2 + 1, r2); ++r) {
                for (int c = Math.max(c1, C1); c < Math.min(C2 + 1, c2); ++c) {
                    table[r - R1][c - C1] = BLACK;
                }
            }
            return;
        }

        int gap = (r2 - r1) / N;
        for (int i = 0; i < N; ++i)
            for (int j = 0; j < N; ++j) {
                if (isBlack(i, j))
                    color(r1 + gap * i, c1 + gap * j, r1 + gap * (i + 1), c1 + gap * (j + 1), BLACK, NONE);
                else
                    color(r1 + gap * i, c1 + gap * j, r1 + gap * (i + 1), c1 + gap * (j + 1), WHITE, depth - 1);
            }
    }

    private static boolean isIn(int r, int c) {
        return R1 <= r && r <= R2 && C1 <= c && c <= C2;
    }

    private static boolean isBlack(int r, int c) {
        return lb <= r && r <= ub && lb <= c && c <= ub;
    }
}
