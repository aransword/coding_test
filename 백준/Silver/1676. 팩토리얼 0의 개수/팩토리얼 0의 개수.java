import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        int cnt = 0;

        if(N < 5) {
            sb.append(cnt);
        } else {
            for(int i = 5; i <= N; i += 5) {
                if(i % 125 == 0) {
                    cnt += 3;
                } else if(i % 25 == 0) {
                    cnt += 2;
                } else {
                    cnt += 1;
                }
            }

            sb.append(cnt);
        }

        System.out.println(sb);
    }
}