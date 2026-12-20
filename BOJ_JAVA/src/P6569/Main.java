package P6569;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final long NONE = -1L;

    static int h, w;
    static long[][] cache;

    public static void main(String[] args) throws IOException {
        while (initialize())
            solve();
        System.out.print(sb);
    }

    private static boolean initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        h = Integer.parseInt(st.nextToken());
        w = Integer.parseInt(st.nextToken());
        if (h == 0 & w == 0)
            return false;

        cache = new long[h * w][1 << (w + 1)];
        for (long[] row : cache)
            Arrays.fill(row, NONE);
        return true;
    }

    private static void solve() {
        sb.append(DFS(0, 0)).append('\n');
    }

    private static long DFS(int index, int mask) {
        if (index == h * w - 1)
            return (long) (mask & 1);
        else if (cache[index][mask] != NONE)
            return cache[index][mask];
        else if ((mask & 1) == 1)
            return DFS(index + 1, mask >> 1);

        cache[index][mask] = 0L;
        if ((mask & 2) == 0 && index % w != w - 1)
            cache[index][mask] += DFS(index + 1, 1 | (mask >> 1));
        if ((mask & (1 << w)) == 0 && index / w != h - 1)
            cache[index][mask] += DFS(index + 1, (1 << (w - 1)) | (mask >> 1));
        return cache[index][mask];
    }
}
