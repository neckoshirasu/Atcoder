
import java.util.Scanner;


public class b {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int N = stdIn.nextInt();
        int M = stdIn.nextInt();

        int A[] = new int[N];
        int B[] = new int[N];

        //入力
        for(int i = 0; i < N; i++){
            
                A[i] = stdIn.nextInt();
                B[i] = 0;
        }


        int a = 0;
        int count = 0;

        for(int i = 0; i < M; i++){
            for(int j = 0; j < N; j++){
                a = (A[j] % 10);
                // System.out.println("a = " + a);
                count += a;

            }
        
            //判別と得点
            if(count == N || count == 0){
                for (int j = 0; j < N; j++) {
                    B[j] += 1;
                }
            }else if(count <= (N / 2)){
                for (int j = 0; j < N; j++) {
                    if(A[j] % 10 == 1){
                        B[j] += 1;
                    }
                }
            }else{
                for (int j = 0; j < N; j++) {
                    if(A[j] % 10 == 0){
                        B[j] += 1;
                    }
                }
            }

            //更新
            for(int j = 0; j < N; j++){
                A[j] = (int) (A[j] / 10);
                System.out.println("A[" + j + "] = " + A[j]);
                System.out.println("B[" + j + "] = " + B[j]);
            }
            a = 0;
            count = 0;
            
                System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        }
        //勝敗
        int max = B[0];
        for(int i = 0; i < B.length; i++){
            System.out.println("B[" + i + "] = " + B[i]);
            if(B[i] > max){
                max = B[i];
            }
        }
        boolean flag = false;

        for(int i = 0; i < B.length; i++){
            if(B[i] == max && flag == false){
                System.out.print(i + 1);
                flag  = true;
            }else if(B[i] == max && flag == true){
                System.out.print(" " + (i + 1) );
            }
        }
    }
}

