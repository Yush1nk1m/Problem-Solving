package P1035;

import java.io.*;
import java.util.*;

public class Main {

    static class Coords {

        int r, c;

        public Coords(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    static class State {

        private static int total = NONE;
        private int[][] board = new int[5][5];

        public State(int[][] board) {
            for (int r = 0; r < 5; ++r)
                for (int c = 0; c < 5; ++c)
                    this.board[r][c] = board[r][c];
            if (total == NONE) {
                total = 0;
                for (int r = 0; r < 5; ++r)
                    for (int c = 0; c < 5; ++c)
                        total += board[r][c];
            }
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            State state = (State) o;
            return Objects.deepEquals(board, state.board);
        }

        @Override
        public int hashCode() {
            return Arrays.deepHashCode(board);
        }

        public int[][] getBoard() {
            return board;
        }

        public boolean isConnected() {
            int count = 0;
            Queue<Coords> queue = new LinkedList<>();
            boolean[][] visited = new boolean[5][5];

            Outer: for (int r = 0; r < 5; ++r)
                for (int c = 0; c < 5; ++c)
                    if (board[r][c] == SEGMENT) {
                        queue.offer(new Coords(r, c));
                        visited[r][c] = true;
                        ++count;
                        break Outer;
                    }

            while (!queue.isEmpty()) {
                Coords curr = queue.poll();
                for (int d = 0; d < 4; ++d) {
                    int r = curr.r + dr[d], c = curr.c + dc[d];
                    if (!isValidPoint(r, c) || visited[r][c])
                        continue;
                    visited[r][c] = true;
                    if (board[r][c] == SEGMENT) {
                        queue.offer(new Coords(r, c));
                        ++count;
                    }
                }
            }

            return count == total;
        }
    }

    static final int NONE = -1;
    static final int EMPTY = 0;
    static final int SEGMENT = 1;
    static final int[] dr = { -1, 0, 1, 0 };
    static final int[] dc = { 0, -1, 0, 1 };

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static Queue<State> queue = new LinkedList<>();
    static Set<State> set = new HashSet<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        int[][] board = new int[5][5];
        for (int r = 0; r < 5; ++r) {
            String line = br.readLine();
            for (int c = 0; c < 5; ++c)
                if (line.charAt(c) == '*')
                    board[r][c] = SEGMENT;
        }
        State state = new State(board);
        queue.offer(state);
        set.add(state);
    }

    private static void solve() {
        int step = 0;
        Outer: while (!queue.isEmpty()) {
            int size = queue.size();
            while (size-- > 0) {
                State curr = queue.poll();
                if (curr.isConnected())
                    break Outer;

                int[][] board = curr.getBoard();
                List<Coords> list = new ArrayList<>();
                for (int r = 0; r < 5; ++r)
                    for (int c = 0; c < 5; ++c)
                        if (board[r][c] == SEGMENT)
                            list.add(new Coords(r, c));

                for (Coords src : list)
                    for (int d = 0; d < 4; ++d) {
                        Coords dest = new Coords(
                                src.r + dr[d],
                                src.c + dc[d]
                        );
                        if (!isValidPoint(dest) || board[dest.r][dest.c] == SEGMENT)
                            continue;

                        board[src.r][src.c] = EMPTY;
                        board[dest.r][dest.c] = SEGMENT;

                        State next = new State(board);
                        if (!set.contains(next)) {
                            set.add(next);
                            queue.offer(next);
                        }

                        board[src.r][src.c] = SEGMENT;
                        board[dest.r][dest.c] = EMPTY;
                    }
            }
            ++step;
        }

        System.out.println(step);
    }

    private static boolean isValidPoint(int r, int c) {
        return 0 <= r && r < 5 && 0 <= c && c < 5;
    }

    private static boolean isValidPoint(Coords coords) {
        return isValidPoint(coords.r, coords.c);
    }
}
