
import java.util.Scanner;

public class a {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int M = stdIn.nextInt();
        int D = stdIn.nextInt();

        if(M == 1 && D == 7){
            System.out.println("Yes");
        }
        else if(M == 3 && D == 3){
            System.out.println("Yes");
        }
        else if(M == 5 && D == 5){
            System.out.println("Yes");
        }
        else if(M == 7 && D == 7){
            System.out.println("Yes");
        }
        else if(M == 9 && D == 9){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }

    }
}
