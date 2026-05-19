import java.util.*;

public class a{
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        String input = stdIn.nextLine();

        Set<Character> a = new HashSet<>();
        
        for(int i = 0;i < input.length(); i++){
            char ch = input.charAt(i); 
            if(ch >= 'a' && ch <= 'z'){
                a.add(ch);
            }
        }

        for(char c = 'a'; c <= 'z'; c++){
            if(!a.contains(c)){
                System.out.print(c);
                break;
            }
            
        }
    }
}