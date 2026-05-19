import java.util.Scanner;


public class a {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        
        int n = stdIn.nextInt();
        String a[] = new String[n];
        String b[] = new String[n];
        

        //並列
        for(int i = 0;i < a.length; i++){
            a[i] = stdIn.next();
        }
        
        for(int i = 0;i < b.length; i++){
            b[i] = stdIn.next();
        }
        int x = 0;
        int y = 0;
        int min = n;
        for(int i = 0; i < n; i++){
            if(a[i].equals(b[i])){
                x = i;
                System.err.println(x - y);
                if(x - y < min)
                    min = x - y;
            }
            y = i;     
        }  

    }
    
}
