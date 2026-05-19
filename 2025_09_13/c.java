
import java.util.Scanner;



public class c {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int N = stdIn.nextInt();
        int Q = stdIn.nextInt();
        long A[] = new long[N];
        long B[] = new long[N];
    
        long min[] = new long[N];
        long ans = 0, m = 0;
        
        //入力
        for(int i = 0; i < N;i++){
            A[i] = stdIn.nextInt();
        }
        
        for(int i = 0; i < N;i++){
            B[i] = stdIn.nextInt();
        }

        for(int i = 0; i < N; i++){
            m = Math.min(A[i], B[i]);
            min[i] = m;
            // System.out.println("min[" + i + "] = " + min[i]);
            ans += min[i];
            // System.out.println("ans = " + ans);
        }
        

        //変更
        for(int i = 0; i < Q; i++){
            String sousa = stdIn.next();
            int x = stdIn.nextInt();
            int y = stdIn.nextInt();

            ans -= min[x - 1];
            //System.out.println("ans = " + ans);

            //変更
            if(sousa.equals("A")){
                A[x - 1] = y;
                // System.err.println("A[" + (x - 1) + "] = " + A[x - 1]);
            }
            if(sousa.equals("B")){
                B[x - 1] = y;
                //System.err.println("A[" + (x - 1) + "] = " + A[x - 1]);
            }
            m = Math.min(A[x - 1], B[x - 1]);
            // System.out.println(m);
            min[x - 1] = m;
            //System.out.println("min[" + (x - 1) + "] = " + min[x - 1]);

            ans += min[x - 1];
            System.out.println(ans);

            //出力

        }
    }
    
}

