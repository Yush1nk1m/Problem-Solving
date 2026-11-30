package P33535;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M;
    static int[] price, happiness, table;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        price = new int[N];
        happiness = new int[N];
        table = new int[M + 1];

        for (int i = 0; i < N; ++i) {
            st = new StringTokenizer(br.readLine());
            price[i] = Integer.parseInt(st.nextToken());
            happiness[i] = Integer.parseInt(st.nextToken());
        }
    }

    private static void solve() {
        for (int i = 0; i < N; ++i)
            for (int amount = M; amount >= price[i]; --amount)
                table[amount] = Math.max(table[amount], happiness[i] + table[amount - price[i]]);
        System.out.println(table[M]);
    }
}
