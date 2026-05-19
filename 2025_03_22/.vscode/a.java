
import java.util.Scanner;
public class a {
    public static void main(String[] args) { 
        Scanner stdIn = new Scanner(System.in);
        int n = stdIn.nextInt();

        String a[] = new String[n];

        for(int i = 0; i < a.length; i++){
            a[i] = "-";
        }
        if(a.length % 2 == 0){
            a[a.length / 2] = "=";
            a[a.length / 2 - 1] = "=";
        }
        if(a.length % 2 == 1){
            a[a.length / 2] = "=";
        }
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i]);
        }
    }
}