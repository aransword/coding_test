import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for(int i = 0; i < T; i++) {
            String[] data = br.readLine().split(" ");
            int H = Integer.parseInt(data[0]);
            int N = Integer.parseInt(data[2]);

            int floor = N % H;
            int roomNum = 0;
            if(floor == 0) {
                floor = H;
                roomNum = N / H;
            } else {
                roomNum = N / H + 1;
            }

            if(roomNum < 10) {
                sb.append(floor).append(0).append(roomNum);
            } else {
                sb.append(floor).append(roomNum);
            }

            sb.append('\n');

        }
        System.out.println(sb);
    }
}