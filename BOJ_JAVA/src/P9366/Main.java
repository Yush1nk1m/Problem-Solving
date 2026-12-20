package P9366;

import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static int T, A, B, C;

    public static void main(String[] args) throws IOException {
        T = Integer.parseInt(br.readLine());
        for (int t = 1; t <= T; ++t) {
            st = new StringTokenizer(br.readLine());
            A = Integer.parseInt(st.nextToken());
            B = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());
            if (B < C) { int temp = B; B = C; C = temp; }
            if (A < B) { int temp = A; A = B; B = temp; }
            if (B < C) { int temp = B; B = C; C = temp; }

            sb.append("Case #").append(t).append(": ");
            if (A >= B + C)
                sb.append("invalid!\n");
            else if (A == B && B == C)
                sb.append("equilateral\n");
            else if (A == B || B == C || A == C)
                sb.append("isosceles\n");
            else if (A != B && B != C && A != C)
                sb.append("scalene\n");
        }
        System.out.print(sb);
    }
}
