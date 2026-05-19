import java.util.*;

public class a {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int x = stdIn.nextInt();
        int y = stdIn.nextInt();

        if(x + y > 12){
            System.out.println(x + y - 12);
        }else{
            System.out.println(x + y);

        }
    }
    
}
