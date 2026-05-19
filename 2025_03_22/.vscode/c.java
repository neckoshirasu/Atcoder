import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class c {
    static Scanner stdIn = new Scanner(System.in);

    public static void main(String[] args) { 
        int n = stdIn.nextInt();
        //配列作成
        int[] a = MakeArray(n);
        
        int count = 0;
        Set<Integer> set = new HashSet<>(); 
        for(int num : a){
            if(set.contains(num)){
                count += 1;
            }else{
                set.add(num);
            }
        }
        if(count < set.size()){  
            int max = Collections.max(set);
            System.out.println(max);
        }else
            System.out.println("-1");


    }
    static int[] MakeArray(int n){
        int a[] = new int[n];
        for(int i = 0; i < a.length;i++){
            a[i] = stdIn.nextInt();
        }
        return a;
    }
}
