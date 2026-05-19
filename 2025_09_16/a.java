import java.util.*;

public class a {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int N = stdIn.nextInt();
        String S[] = new String[N];

        for(int i = 0; i < N; i++){
            S[i] = stdIn.next();
        }

        int x = stdIn.nextInt();
        String Y = stdIn.next();

        for(int i = 0; i < N; i++){
            if(S[i].equals(Y)){
                System.out.println("Yes");
                return;
            }
        }
        System.out.println("No");
    }
}
