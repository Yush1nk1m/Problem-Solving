package P14700;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int NONE = -1;
    static final int MOD = 1_000_000_007;

    static int N, M;
    static int[][] cache;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        if (N < M) { int temp = N; N = M; M = temp; }

        cache = new int[N * M][1 << (M + 2)];
        for (int[] row : cache)
            Arrays.fill(row, NONE);
    }

    private static void solve() {
        System.out.print(DFS(0, 0));
    }

    private static int DFS(int index, int mask) {
        if (index == N * M)
            return 1;
        else if (cache[index][mask] != NONE)
            return cache[index][mask];

        cache[index][mask] = 0;
        cache[index][mask] += DFS(index + 1, mask >> 1);
        cache[index][mask] %= MOD;
        if (index % M == 0 || (index % M != 0 && ((mask & 1) == 0 || (mask & 2) == 0 || (mask & (1 << M)) == 0))) {
            cache[index][mask] += DFS(index + 1, (1 << M) | (mask >> 1));
            cache[index][mask] %= MOD;
        }
        return cache[index][mask];
    }
}
