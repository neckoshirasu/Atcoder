import java.util.Scanner;

public class c {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        int n = stdIn.nextInt();
        int m = stdIn.nextInt();
        
        
        int a[] = new int[m];
        int b[] = new int [m];
        boolean x = true;
        int count = 0;
        for(int i = 0; i < m; i++){
            a[i] = stdIn.nextInt();
            b[i] = stdIn.nextInt();
        }
        
        if(n < m){
            for(int i = 0; i < m; i++){
                if(a[i] == b[i]){
                    count++;
                }
                for(int j = 0; j < i; j++){
                    if(a[i] == b[j] && b[i] == a[j]){
                        count++;
                    }
                } 
            }
            if(count  > m - n)
                x = false;
        }else if(m == n){
            for(int i = 0;i < m ; i++){
                if(a[i] == b[i]){
                    x = false;
                    break;
                }
            }
        }else{
            x = false;
        }

        if (x) {
            System.out.println("Yes");
        }else{
            System.out.println("No");
        } 
    }
}
