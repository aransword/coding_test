import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        int cnt = 1;
        int top = 1;
        int bottom = 1;

        while(true) {
            if(N >= bottom && N <= top) {
                break;
            }

            bottom = top + 1;
            top = cnt * 6 + bottom - 1;
            cnt++;
        }

        sb.append(cnt);
        System.out.println(sb);
    }
}