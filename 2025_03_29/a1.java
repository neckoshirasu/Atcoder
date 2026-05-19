import java.util.Scanner;

public class a1 {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        
        int n = stdIn.nextInt();
        String str = stdIn.next();
        String a = stdIn.next();
        int x = 0;
        for(int i = 0; i < n; i++){
            if(str.charAt(i) != (a.charAt(i))){
                x++;
            }
        }
        System.out.println(x);
    }
    
}
