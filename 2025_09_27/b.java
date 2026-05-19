import java.util.Scanner;

public class b {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        
        //入力
        int N = stdIn.nextInt();
        int A[] = new int[N];
        for(int i = 0; i < N; i++){ 
            A[i] = stdIn.nextInt();
        }
        int B[] = new int[N];
        for(int i = 0; i < N; i++){
            B[i] = i + 1;
        }

        int dup = 0;

        for(int i = 0; i < N; i++){
            for(int j = i + 1; j < N; j++){
                if(A[i] != -1 && A[i] == A[j]){
                    dup++;
                }
            }
        }

        if(dup > 0){
            System.out.println("No");
        } else {
            for(int i = 0; i < N; i++){
                if(A[i] != -1){
                    int t =  B[i];
                    
                    for(int j = 0; j < N; j++){
                        if(B[j] == A[i] ){
                            B[j] = t;
                            break;
                        }
                    }
                    B[i] = A[i];
                }
            }

            //出
            System.out.println("Yes");
            System.out.print(B[0]);
            for(int i = 1; i < N; i++){
                System.out.print(" " + B[i]);
            }  
        }
    }
}
