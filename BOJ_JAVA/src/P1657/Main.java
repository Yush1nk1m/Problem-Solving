package P1657;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int NONE = -1, RIGHT = 0, DOWN = 1;
    static final int[][] score = {
            {   10, 8,  7,  5,  0,  1   },
            {   8,  6,  4,  3,  0,  1   },
            {   7,  4,  3,  2,  0,  1   },
            {   5,  3,  2,  2,  0,  1   },
            {   0,  0,  0,  0,  0,  0   },
            {   1,  1,  1,  1,  0,  0   }
    };

    static int N, M;
    static int[][] board, cache;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        board = new int[N][M];
        cache = new int[N * M][1 << (M + 1)];
        for (int[] row : cache)
            Arrays.fill(row, NONE);

        for (int r = 0; r < N; ++r) {
            String line = br.readLine();
            for (int c = 0; c < M; ++c)
                board[r][c] = (int) (line.charAt(c) - 'A');
        }
    }

    private static void solve() {
        System.out.print(DFS(0, 0));
    }

    private static int DFS(int index, int mask) {
        if (index >= N * M)
            return 0;
        else if (cache[index][mask] != NONE)
            return cache[index][mask];
        else if ((mask & 1) == 1)
            return DFS(index + 1, mask >> 1);

        cache[index][mask] = DFS(index + 1, mask >> 1);
        if ((index % M) != M - 1 && (mask & 2) == 0)
            cache[index][mask] = Math.max(
                    cache[index][mask],
                    getScore(index, RIGHT) + DFS(index + 1, 1 | (mask >> 1))
            );
        if ((index / M) != N - 1 && (mask & (1 << M)) == 0)
            cache[index][mask] = Math.max(
                    cache[index][mask],
                    getScore(index, DOWN) + DFS(index + 1, (1 << (M - 1)) | (mask >> 1))
            );
        return cache[index][mask];
    }

    private static int getScore(int index, int direction) {
        int r = index / M, c = index % M;
        return direction == RIGHT
                ? score[board[r][c]][board[r][c + 1]]
                : score[board[r][c]][board[r + 1][c]];
    }
}
