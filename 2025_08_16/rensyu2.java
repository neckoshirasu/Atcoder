import java.util.*;

public class rensyu2 {
    public static void main(String[] args) {
        Scanner stdIn  = new Scanner(System.in);

        String s = stdIn.next();
        double x = 0;
        double max = 0;
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == 't'){
                list.add(i);
            }
        }

        for(int i = 0; i < list.size() - 1; i++){
            for(int j = i + 1 ; j < list.size(); j++){
                try {
                    x = (double)(j - i + 1 - 2) / (list.get(j) - list.get(i) + 1- 2); 

                    if(x > max)
                        max = x;                    
                } catch (ArithmeticException e) {
                    x = 0;
                }

            }
        }
        System.out.println(max);
    }
}

