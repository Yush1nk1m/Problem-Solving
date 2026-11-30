package P1009;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int T;
    static int a, b;

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            initialize();
            solve();
        }
        System.out.println(sb);
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        a = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());
    }

    private static void solve() {
        int target = 1;
        for (int i = 0; i < b; ++i) {
            target *= a;
            target %= 10;
        }
        sb.append(target == 0 ? 10 : target).append('\n');
    }
}
