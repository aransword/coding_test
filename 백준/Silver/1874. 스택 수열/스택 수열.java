import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        int top = 0;

        Stack<Integer> st = new Stack<>();
        boolean isPossible = true;

        for(int i = 0; i < n; i++) {
            int x = Integer.parseInt(br.readLine());

            if(!isPossible) continue;

            if(st.isEmpty()) {
                for(int a = top + 1; a <= x; a++) {
                    sb.append('+').append('\n');
                    st.push(a);
                }
                top = x;
                sb.append('-').append('\n');
                st.pop();
            } else {
                if(x < st.peek()) {
                    isPossible = false;
                } else if(x == st.peek()) {
                    sb.append('-').append('\n');
                    st.pop();
                } else {
                    for(int a = top + 1; a <= x; a++) {
                        sb.append('+').append('\n');
                        st.push(a);
                    }
                    top = x;
                    sb.append('-').append('\n');
                    st.pop();
                }
            }
        }

        if(isPossible) System.out.println(sb);
        else System.out.println("NO");
    }
}