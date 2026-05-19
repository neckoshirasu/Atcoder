import java.util.Scanner;

public class c2 {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int N = stdIn.nextInt();
        int x[] = new int[N];
        int y[] = new int[N];

        for(int i = 0; i < N; i++){
            x[i] = stdIn.nextInt();
            y[i] = stdIn.nextInt();
        }
    
        int minX = x[0];
        int minY = y[0];
        int maxX = x[0];
        int maxY = y[0];

        for(int i = 0; i < N; i++){
            if(minX > x[i]){
                minX = x[i];
            }
            if(minY > y[i]){
                minY = y[i];
            }
            if(maxX < x[i]){
                maxX = x[i];
            }
            if(maxY < y[i]){
                maxY = y[i];
            }
        }
        int distanceX = (maxX - minX );
        int distanceY = (maxY - minY);
    

        if(distanceX >= distanceY){
            System.out.println((distanceX + 1) / 2);
        }else{
            System.out.println((distanceY + 1) / 2);
        }
    }
    
}
