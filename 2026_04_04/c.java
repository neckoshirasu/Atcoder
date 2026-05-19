
import java.util.Map;
import java.util.Scanner;

public class c {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        //入力
        int N = stdIn.nextInt();
        Map<Integer, Integer> map = new java.util.HashMap<>();
        for(int i = 0; i < N; i++){
            int A = stdIn.nextInt();
            int B = stdIn.nextInt();
            map.put(A, B);
        }

        int M = stdIn.nextInt();
        String str[] = new String[M];
        for(int i = 0; i < M; i++){
            str[i] = stdIn.next();
        }
    }   
}
