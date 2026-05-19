import java.util.*;

public class a {
    public static void main(String[] args) {
        
        Scanner stdIn = new Scanner(System.in);
        int N = stdIn.nextInt();
        int ans = 0;
        for(int i = 1; i <= N; i++){
        double A = Math.pow(-1, i);

            double B = i * i * i;
            double C = A * B;
            ans += C;
        }

        System.out.println(ans);
    }
}
