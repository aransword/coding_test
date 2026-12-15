import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        int[] maxProfit = new int[N];

        // 각 날짜의 최대 이윤을 쌓아나가는 방식.
        for(int i = 0; i < N; i++) {
            String[] data = br.readLine().split(" ");
            int T = Integer.parseInt(data[0]);
            int P = Integer.parseInt(data[1]);

            if(i == 0) {
                if(T - 1 < N) maxProfit[T - 1] = P;
                continue;
            }

            if(i + T - 1 >= N) continue;

            int maximum = 0;
            for(int j = 0; j < i; j++) {
                if(maximum < maxProfit[j]) maximum = maxProfit[j];
            }

            if(maxProfit[i + T - 1] < maximum + P) maxProfit[i + T - 1] = maximum + P;
        }

        int answer = 0;
        for(int i = 0; i < N; i++) {
            if(answer < maxProfit[i]) answer = maxProfit[i];
        }

        System.out.println(answer);
    }
}