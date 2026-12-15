import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        // 이친수는 N - 1 자리수에 0이나 1을 붙임으로써 만들어낼 수 있다.
        // 0은 모든 경우의 수에 적용이 가능한 반면,
        // 1은 마지막 자리가 0이어야 가능하다.
        // 즉, 0을 붙일 수 있는 경우의 수는 N - 1 자리수의 개수만큼이고,
        // 1을 붙일 수 있는 경우의 수는 N - 2 자리수에 0을 붙인 개수만큼이 된다.
        // 이는 N - 2 자리수의 개수만큼과 같다.

        // N = 3
        // 101, 100
        // N = 4
        // 1001, 1000, 1010
        // N = 5
        // 10010, 10000, 10001, 10101, 10100
        // N = 6
        // 100000, 100001, 100010, 100100, 101000, 100101, 101001, 101010

        // 이를 보면, N = 3에 0을 붙인 케이스에는 1이 가능하기 때문에 N = 5일때 끝이 1인 경우는 2개,
        // N = 4에 0을 붙이는 것은 모두 가능하므로 끝이 0인 경우는 3개이다.

        long[] pinary = new long[N + 1];

        pinary[1] = 1;

        if(N >= 3) {
            pinary[2] = 1;
            for(int i = 3; i <= N; i++) {
                pinary[i] = pinary[i - 1] + pinary[i - 2];
            }
        } else if(N == 2) {
            pinary[2] = 1;
        }

        sb.append(pinary[N]);
        System.out.println(sb);
    }
}