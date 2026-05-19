import java.util.Scanner;

public class rensyu {
    public static void main(String[] args) {
        Scanner stdIn  = new Scanner(System.in);
        //文字列を入力
        int N = stdIn.nextInt();

        //文字数

        String S = stdIn.next();

        if(N < 3)
            System.out.println("No");
        else{
            if(S.lastIndexOf("tea") == (N - 3))
                System.out.println("Yes");
            else{
                System.out.println("No");
            }
        }
        
    }
}

