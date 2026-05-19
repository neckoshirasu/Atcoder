
import java.util.Arrays;
import java.util.Scanner;


public class b {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int n = stdIn.nextInt();

        int a[] = new int[n];
        int b[] = new int[n];
        int c[] = new int[n];

        //入力
        for(int i = 0; i <a.length; i++){
            a[i] = stdIn.nextInt();
        }
        //コピー
        for(int i = 0;i < a.length; i++){
            c[i] = a[i];
        }
        //System.out.println(Arrays.toString(c));

        int r = 1;
        int max = c[0];
        int min = c[0];
        int dup = 0;
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < a.length; j++){
                if(max <= c[j]){
                    max = c[j];
                    b[j] = r;
                    System.out.println(Arrays.toString(b));
                        
                }
                if(min > a[j]){
                    min = c[j];
                }
                
            }
            for(int j = 0; j < a.length; j++){
                if(a[j] == max){
                    c[j] = 0;
                    dup++;
                    //System.out.println("aaa" + dup);
                }
                    
            }
            //System.out.println(Arrays.toString(c));

            r++;
            if(dup > 1){
                r += (dup - 1);
            }
            dup = 0;
            max = min;
        }
        
        for(int i = 0; i < b.length; i++){
            System.out.println(b[i]);
        }
    }
}
