package P1037;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N;
    static long[] numbers;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        numbers = new long[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i)
            numbers[i] = Long.parseLong(st.nextToken());
    }

    private static void solve() {
        Arrays.sort(numbers);
        System.out.print(numbers[0] * numbers[numbers.length - 1]);
    }
}
