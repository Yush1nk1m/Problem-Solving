package P2891;

import java.io.*;
import java.util.*;

public class Solution {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static final char EMPTY = '-';

    static int T;
    static boolean terminated;
    static int[] rows = new int[6];
    static int[] cols = new int[6];
    static int[][] areas = new int[3][2];
    static char[][][] table = new char[6][6][];

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        for (int x = 1; x <= T; ++x) {
            initialize();
            solve(x);
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        terminated = false;
        Arrays.fill(rows, 0);
        Arrays.fill(cols, 0);
        for (int[] vec : areas)
            Arrays.fill(vec, 0);
        for (int r = 0; r < 6; ++r) {
            st = new StringTokenizer(br.readLine());
            for (int c = 0; c < 6; ++c) {
                table[r][c] = st.nextToken().toCharArray();
                if (table[r][c][0] != EMPTY) {
                    rows[r] |= (1 << (table[r][c][0] - '0'));
                    cols[c] |= (1 << (table[r][c][0] - '0'));
                    areas[r / 2][c / 3] |= (1 << (table[r][c][0] - '0'));
                }
                if (table[r][c].length == 3 && table[r][c][2] != EMPTY) {
                    rows[r] |= (1 << (table[r][c][2] - '0'));
                    cols[c] |= (1 << (table[r][c][2] - '0'));
                    areas[r / 2][c / 3] |= (1 << (table[r][c][2] - '0'));
                }
            }
        }
    }

    private static void solve(int x) {
        sb.append('#').append(x).append('\n');
        DFS(0, 0);
    }

    private static void DFS(int row, int col) {
        if (terminated) return;
        else if (row == 6) {
            for (int r = 0; r < 6; ++r) {
                for (int c = 0; c < 6; ++c)
                    sb.append(table[r][c]).append(' ');
                sb.append('\n');
            }
            terminated = true;
            return;
        }

        if (!isEmpty(table[row][col])) {
            DFS(row + (col + 1) / 6, (col + 1) % 6);
        } else {
            List<Integer> candidates = new ArrayList<>();
            for (int number = 1; number <= 9; ++number)
                if ((rows[row] & (1 << number)) == 0 && ((cols[col] & (1 << number)) == 0) && (areas[row / 2][col / 3] & (1 << number)) == 0)
                    candidates.add(number);

            if (table[row][col].length == 1) {
                for (int number : candidates) {
                    table[row][col][0] = (char) ('0' + number);
                    rows[row] |= (1 << number);
                    cols[col] |= (1 << number);
                    areas[row / 2][col / 3] |= (1 << number);
                    DFS(row + (col + 1) / 6, (col + 1) % 6);
                    table[row][col][0] = EMPTY;
                    rows[row] ^= (1 << number);
                    cols[col] ^= (1 << number);
                    areas[row / 2][col / 3] ^= (1 << number);
                }
            } else if (getEmptyCount(table[row][col]) == 2) {
                for (int i = 0; i < candidates.size() - 1; ++i)
                    for (int j = i + 1; j < candidates.size(); ++j) {
                        int number1 = candidates.get(i);
                        int number2 = candidates.get(j);

                        table[row][col][0] = (char) ('0' + number1);
                        table[row][col][2] = (char) ('0' + number2);
                        rows[row] |= (1 << number1);
                        rows[row] |= (1 << number2);
                        cols[col] |= (1 << number1);
                        cols[col] |= (1 << number2);
                        areas[row / 2][col / 3] |= (1 << number1);
                        areas[row / 2][col / 3] |= (1 << number2);
                        DFS(row + (col + 1) / 6, (col + 1) % 6);
                        table[row][col][0] = EMPTY;
                        table[row][col][2] = EMPTY;
                        rows[row] ^= (1 << number1);
                        rows[row] ^= (1 << number2);
                        cols[col] ^= (1 << number1);
                        cols[col] ^= (1 << number2);
                        areas[row / 2][col / 3] ^= (1 << number1);
                        areas[row / 2][col / 3] ^= (1 << number2);
                    }
            } else if (table[row][col][0] == EMPTY) {
                for (int number : candidates)
                    if (number < (int) (table[row][col][2] - '0')) {
                        table[row][col][0] = (char) ('0' + number);
                        rows[row] |= (1 << number);
                        cols[col] |= (1 << number);
                        areas[row / 2][col / 3] |= (1 << number);
                        DFS(row + (col + 1) / 6, (col + 1) % 6);
                        table[row][col][0] = EMPTY;
                        rows[row] ^= (1 << number);
                        cols[col] ^= (1 << number);
                        areas[row / 2][col / 3] ^= (1 << number);
                    }
            } else if (table[row][col][2] == EMPTY) {
                for (int number : candidates)
                    if (number > (int) (table[row][col][0] - '0')) {
                        table[row][col][2] = (char) ('0' + number);
                        rows[row] |= (1 << number);
                        cols[col] |= (1 << number);
                        areas[row / 2][col / 3] |= (1 << number);
                        DFS(row + (col + 1) / 6, (col + 1) % 6);
                        table[row][col][2] = EMPTY;
                        rows[row] ^= (1 << number);
                        cols[col] ^= (1 << number);
                        areas[row / 2][col / 3] ^= (1 << number);
                    }
            }
        }
    }

    private static boolean isEmpty(char[] pattern) {
        return getEmptyCount(pattern) != 0;
    }

    private static int getEmptyCount(char[] pattern) {
        int count = 0;
        for (char c : pattern)
            if (c == EMPTY)
                ++count;
        return count;
    }
}
