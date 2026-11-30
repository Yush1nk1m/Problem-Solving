package P1038;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static int N;
    static List<Long> list = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
    }

    private static void solve() {
        for (long init = 0L; init < 10L; ++init)
            find(init);
        Collections.sort(list);
        System.out.println(N < 1023 ? list.get(N) : -1);
    }

    private static void find(long number) {
        list.add(number);
        long left = (number / 10L) % 10L, curr = number % 10L;
        if (curr + 1L < left)
            find(number + 1L);
        if (curr > 0L)
            find(number * 10L);
    }
}
