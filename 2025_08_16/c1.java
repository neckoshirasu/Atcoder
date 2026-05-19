import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;


public class c1 {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        int N = stdIn.nextInt();
        int x,y;

        //入力
        HashSet<Point>[] sets = new HashSet[N];
        for(int i = 0; i < sets.length;i++){
            sets[i] = new HashSet<>();
        }

        for(int i = 0; i < N; i++){
            x = stdIn.nextInt();
            y = stdIn.nextInt();

            sets[i].add(new Point(x, y));
        }
        
        int count = 0;
        boolean nunn = false;

        while(nunn == false){
            for(int i = 0; i < N ;i++){
                sets[i].add(new Point(x , y));
            }

        }
        
    }
}

class Point{
    private int x;
    private  int y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

        // equals と hashCode をオーバーライドするのが超重要！
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;            // 同一オブジェクトなら true
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;   // 座標が同じなら等しい
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);             // x と y でハッシュを作成
    }
}