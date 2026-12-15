import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String[] data = br.readLine().split(" ");
        int N = Integer.parseInt(data[0]);
        int M = Integer.parseInt(data[1]);

        if(N < M) {
            System.out.println(1);
        } else if(N == M) {
            System.out.println(2);
        } else {
            // x초가 주어졌을 때 가능한 스킬 조합의 수
            // skills[x] = skills[x - M] + skills[x - 1]
            // 맨 마지막이 B로 끝나는 경우의 수와 A로 끝나는 경우의 수의 합
            int[] skills = new int[N + 1];
            
            for(int i = 1; i < M; i++) {
                skills[i] = 1;
            }

            skills[M] = 2;

            for(int i = M + 1; i <= N; i++) {
                skills[i] = (skills[i - M] + skills[i - 1]) % 1000000007;
            }

            System.out.println(skills[N]);
        }
    }
}