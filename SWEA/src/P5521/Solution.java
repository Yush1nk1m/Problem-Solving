package P5521;

import java.io.*;
import java.util.*;

public class Solution {

    static class Invitation {
        int person, chance;

        public Invitation(int person, int chance) {
            this.person = person;
            this.chance = chance;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int T, N, M;
    static Set<Integer>[] graph;
    static Set<Integer> set = new HashSet<>();
    static Queue<Invitation> queue = new LinkedList<>();

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        for (int x = 1; x <= T; ++x) {
            initialize();
            solve(x);
        }
        System.out.print(sb);
    }

    private static void initialize() throws IOException {
        set.clear();
        queue.clear();
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        graph = new Set[N + 1];
        for (int i = 1; i <= N; ++i)
            graph[i] = new HashSet<>();
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            graph[a].add(b);
            graph[b].add(a);
        }
    }

    private static void solve(int x) {
        sb.append('#').append(x).append(' ');

        int count = 0;
        set.add(1);
        queue.offer(new Invitation(1, 2));
        while (!queue.isEmpty()) {
            Invitation invitation = queue.poll();
            if (invitation.chance == 0)
                continue;

            for (int next : graph[invitation.person])
                if (!set.contains(next)) {
                    set.add(next);
                    queue.offer(new Invitation(next, invitation.chance - 1));
                    ++count;
                }
        }

        sb.append(count).append('\n');
    }
}
