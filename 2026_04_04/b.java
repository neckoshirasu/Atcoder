
import java.util.Scanner;

public class b {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        //読み込み
        int H = stdIn.nextInt();
        int W = stdIn.nextInt();
        for(int i = 0; i < H; i++){
            for(int j = 0 ; j < W; j++){
                if(i == 0 || i == H - 1 || j == 0 || j == W - 1){
                    System.out.print("#");
                }
                else{
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
