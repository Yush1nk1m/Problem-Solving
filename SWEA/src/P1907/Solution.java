package P1907;

import java.io.*;
import java.util.*;

public class Solution {

    static class Node {
        int r, c;

        public Node(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final char EMPTY = '.';
    static final int[] dr = {-1, -1, -1, 0, 1, 1, 1, 0};
    static final int[] dc = {-1, 0, 1, 1, 1, 0, -1, -1};

    static int T, H, W;
    static char[][] table;
    static int[][] count;
    static boolean[][] visited;
    static Queue<Node> queue = new LinkedList<>();

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        for (int x = 1; x <= T; ++x) {
            initialize();
            solve(x);
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        queue.clear();
        st = new StringTokenizer(br.readLine());
        H = Integer.parseInt(st.nextToken());
        W = Integer.parseInt(st.nextToken());
        table = new char[H][];
        count = new int[H][W];
        visited = new boolean[H][W];
        for (int r = 0; r < H; ++r)
            table[r] = br.readLine().toCharArray();
        for (int r = 0; r < H; ++r)
            for (int c = 0; c < W; ++c)
                count[r][c] = countEmpty(r, c);
    }

    private static int countEmpty(int r, int c) {
        int count = 0;
        for (int d = 0; d < 8; ++d) {
            int nr = r + dr[d], nc = c + dc[d];
            count += isValidPoint(nr, nc) && table[nr][nc] == EMPTY ? 1 : 0;
        }
        return count;
    }

    private static void solve(int x) {
        sb.append('#').append(x).append(' ');

        int time = 0;
        for (int r = 0; r < H; ++r)
            for (int c = 0; c < W; ++c)
                if (isFragile(r, c)) {
                    visited[r][c] = true;
                    queue.offer(new Node(r, c));
                }

        while (!queue.isEmpty()) {
            ++time;
            int size = queue.size();
            while (size-- > 0) {
                Node node = queue.poll();
                for (int d = 0; d < 8; ++d) {
                    int r = node.r + dr[d], c = node.c + dc[d];
                    if (!isValidPoint(r, c))
                        continue;
                    ++count[r][c];
                    if (!isFragile(r, c))
                        continue;
                    visited[r][c] = true;
                    queue.offer(new Node(r, c));
                }
            }
        }

        sb.append(time).append('\n');
    }

    private static boolean isValidPoint(int r, int c) {
        return 0 <= r && r < H && 0 <= c && c < W;
    }

    private static boolean isFragile(int r, int c) {
        return isValidPoint(r, c) && !visited[r][c] && table[r][c] != EMPTY && count[r][c] >= (int) (table[r][c] - '0');
    }
}
