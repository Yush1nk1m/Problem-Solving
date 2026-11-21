package P1022;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int[][] table;
    static int r1, c1, r2, c2;

    static final int BASE = 5_000;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        r1 = Integer.parseInt(st.nextToken());
        c1 = Integer.parseInt(st.nextToken());
        r2 = Integer.parseInt(st.nextToken());
        c2 = Integer.parseInt(st.nextToken());

        table = new int[r2 - r1 + 1][c2 - c1 + 1];
    }

    private static void solve() {
        int pr = BASE + 1, pc = BASE + 1, step = 2, value = 1;
        if (isIn(BASE, BASE))
            table[-r1][-c1] = 1;
        while (pc <= 10000) {
            for (int i = 0; i < step; ++i) {
                ++value;
                if (isIn(--pr, pc))
                    table[pr - BASE - r1][pc - BASE - c1] = value;
            }
            for (int i = 0; i < step; ++i) {
                ++value;
                if (isIn(pr, --pc))
                    table[pr - BASE - r1][pc - BASE - c1] = value;
            }
            for (int i = 0; i < step; ++i) {
                ++value;
                if (isIn(++pr, pc))
                    table[pr - BASE - r1][pc - BASE - c1] = value;
            }
            for (int i = 0; i < step; ++i) {
                ++value;
                if (isIn(pr, ++pc))
                    table[pr - BASE - r1][pc - BASE - c1] = value;
            }

            ++pr;
            ++pc;
            step += 2;
        }

        int maxLen = 0;
        for (int r = 0; r < table.length; ++r) {
            for (int c = 0; c < table[0].length; ++c)
                maxLen = Math.max(maxLen, getLength(table[r][c]));
        }
        for (int r = 0; r < table.length; ++r) {
            for (int c = 0; c < table[0].length; ++c) {
                for (int i = 0; i < maxLen - getLength(table[r][c]); ++i)
                    System.out.print(" ");
                System.out.print(table[r][c] + " ");
            }
            System.out.println();
        }
    }

    private static boolean isIn(int r, int c) {
        return r1 <= r - BASE && r - BASE <= r2 && c1 <= c - BASE && c - BASE <= c2;
    }

    private static int getLength(int value) {
        int len = 0;
        while (value > 0) {
            ++len;
            value /= 10;
        }
        return len;
    }
}
