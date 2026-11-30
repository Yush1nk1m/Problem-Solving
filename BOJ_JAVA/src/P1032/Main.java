package P1032;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static int N;
    static char[] array;

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        N = Integer.parseInt(br.readLine());
        array = br.readLine().toCharArray();
    }

    private static void solve() throws IOException {
        for (int i = 0; i < N - 1; ++i) {
            char[] temp = br.readLine().toCharArray();
            for (int j = 0; j < array.length; ++j)
                array[j] = array[j] != temp[j] ? '?' : array[j];
        }
        System.out.println(array);
    }
}
