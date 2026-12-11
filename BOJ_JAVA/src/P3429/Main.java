package P3429;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int Z, n, height, base;
    static int[] array = new int[(100_000 << 1) + 1], temp = new int[(100_000 << 1) + 1];
    static int[][] trees = new int[2][100_000 << 3], table = new int[2][(100_000 << 1) + 1];

    public static void main(String[] args) throws IOException {
        Z = Integer.parseInt(br.readLine());
        while (Z-- > 0) {
            initialize();
            solve();
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        Arrays.fill(array, 0);
        Arrays.fill(temp, 0);
        for (int[] tree : trees)
            Arrays.fill(tree, 0);

        n = Integer.parseInt(br.readLine());
        height = (int) Math.ceil(Math.log(n + 1) / Math.log(2)) + 1;
        base = 1 << (height - 1);

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; ++i)
            array[i] = Integer.parseInt(st.nextToken());

        compress(array);
    }

    private static void solve() {
        int maxLength = 1;
        update(0, array[0], 1);
        table[0][0] = table[1][0] = 1;
        for (int i = 1; i < n; ++i) {
            int length;

            length = array[i - 1] < array[i] ? table[0][i - 1] + 1 : 1;
            update(0, array[i], length);
            table[0][i] = length;

            length = max(0, 0, array[i] - 1) + 1;
            if (array[i - 1] < array[i])
                length = Math.max(length, table[1][i - 1] + 1);
            update(1, array[i], length);
            table[1][i] = length;

            maxLength = Math.max(maxLength, Math.max(table[0][i], table[1][i]));
        }

        sb.append(maxLength).append('\n');
    }

    private static void compress(int[] array) {
        System.arraycopy(array, 0, temp, 0, n);
        Arrays.sort(temp, 0, n);
        for (int i = 0; i < n; ++i)
            array[i] = binarySearch(temp, n, array[i]) + 1;
    }

    private static int binarySearch(int[] array, int length, int target) {
        int l = 0, h = length - 1, ret = length;

        while (l <= h) {
            int m = (l + h) >> 1;
            if (array[m] < target) {
                l = m + 1;
            } else if (array[m] > target) {
                h = m - 1;
            } else {
                ret = Math.min(ret, m);
                h = m - 1;
            }
        }

        return ret;
    }

    private static void update(int treeIndex, int index, int value) {
        int[] tree = trees[treeIndex];
        index += base;

        tree[index] = Math.max(tree[index], value);
        do {
            index >>= 1;
            tree[index] = Math.max(tree[index << 1], tree[(index << 1) + 1]);
        } while (index > 1);
    }

    private static int max(int treeIndex, int from, int to) {
        int ret = 0;
        int[] tree = trees[treeIndex];
        from += base;
        to += base;

        while (from <= to) {
            if ((from & 1) == 1)
                ret = Math.max(ret, tree[from]);
            from = (from + 1) >> 1;

            if ((to & 1) == 0)
                ret = Math.max(ret, tree[to]);
            to = (to - 1) >> 1;
        }

        return ret;
    }
}
