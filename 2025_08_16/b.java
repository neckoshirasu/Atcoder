import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        //回数
        int Q = stdIn.nextInt();
        int x;
        int y;
        int min = 190;
        int count = 0;
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> answer = new ArrayList<>();
        for(int i = 0; i < Q ; i++){
        
            x = stdIn.nextInt();

            if(x == 1){
                y = stdIn.nextInt();
                list.add(y);
            }
            if(x == 2){
                for(int j = 0; j < list.size(); j++){
                    int z = list.get(j);
                    if(z < min){
                        min = z;
                        count = j;
                    }   
                }
                answer.add(list.get(count));
                list.remove(count);
                min = 190;
                
            }
        }

        for(int i = 0; i<answer.size();i++){
            System.out.println(answer.get(i));
        }
    }
}
