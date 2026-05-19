
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class b {
    
    
    public static void main(String[] args) { 
        Scanner stdIn = new Scanner(System.in);
        //配列作成
        int[] a = new int[7];
        for(int i = 0; i < a.length; i++){
            a[i] = stdIn.nextInt();
        }

        Set<Integer> set = new HashSet<>(); 
        Set<Integer> d = new HashSet<>();
        int count = 0;
        
        for(int num : a){
            if(set.contains(num)){
                count += 1;
                d.add(num);
            }else{
                set.add(num);
            }
        }


        if(count > 3 || count <= 2|| d.size() >= 3){
            System.out.println("No");
        }else{
            System.out.println("Yes");
        }

    }
}
