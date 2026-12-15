import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        if(N == 1) {
            System.out.println(1);
        } else if(N == 2) {
            System.out.println(2);
        } else {
            int[] handshake = new int[N + 1];

            handshake[1] = 1;
            handshake[2] = 2;

            for(int i = 3; i <= N; i++) {
                handshake[i] = (handshake[i - 1] + handshake[i - 2]) % 10;
            }

            System.out.println(handshake[N]);
        }
    }
}