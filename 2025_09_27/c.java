import java.util.Scanner;

public class c {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        long N = stdIn.nextLong();
        long Q = stdIn.nextLong();

        long A[] = new long[(int)N];
        long B[] = new long[(int)N];

        //入力
        for(int i = 0; i < N; i++){
            A[i] = i + 1;
            B[i] = stdIn.nextLong();
        }

        for(int i = 0; i < Q; i++){
            long L = stdIn.nextLong();
            long R = stdIn.nextLong();
            long X = stdIn.nextLong();

            for(int j = (int)(L - 1); j < R; j++){
                if(B[j] < X){
                    long t = A[j];
                    A[j] = A[(int)(L - 1)];
                    A[(int)(L - 1)] = t;
                    L++;
                }
            }
        }
    }
}
