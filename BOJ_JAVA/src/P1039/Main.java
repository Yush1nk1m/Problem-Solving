package P1039;

import java.io.*;
import java.util.*;

public class Main {

    static class Key {

        private char[] number;
        private int chance;

        public Key() {
        }

        public Key(char[] number, int chance) {
            this.number = number;
            this.chance = chance;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Key key = (Key) o;
            return chance == key.chance && Objects.deepEquals(number, key.number);
        }

        @Override
        public int hashCode() {
            return Objects.hash(Arrays.hashCode(number), chance);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static char[] N;
    static int K;
    static Map<Key, Integer> cache = new HashMap<>();

    public static void main(String[] args) throws IOException {
        initialize();
        solve();
    }

    private static void initialize() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = st.nextToken().toCharArray();
        K = Integer.parseInt(st.nextToken());
    }

    private static void solve() {
        System.out.println(DFS(new Key(N, K)));
    }

    private static int DFS(Key key) {
        if (key.number[0] == '0')
            return -1;
        else if (key.chance == 0)
            return Integer.parseInt(new String(key.number));
        else if (cache.containsKey(key))
            return cache.get(key);

        int ret = -1;
        for (int i = 0; i < key.number.length - 1; ++i)
            for (int j = i + 1; j < key.number.length; ++j) {
                char temp = key.number[i];
                key.number[i] = key.number[j];
                key.number[j] = temp;

                ret = Math.max(ret, DFS(new Key(key.number, key.chance - 1)));

                temp = key.number[i];
                key.number[i] = key.number[j];
                key.number[j] = temp;
            }
        cache.put(key, ret);
        return ret;
    }
}
