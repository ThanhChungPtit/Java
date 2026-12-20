import java.util.Scanner ;
import java.math.*;

class Vector2D {
    private int dx ;
    private int dy ;

    public Vector2D(int dx, int dy) {
        this.dx=dx ;
        this.dy=dy ;
    }

    public int getDx() {
        return dx ;
    }
    public int getDy() {
        return dy ;
    }
    public void translate(int tx, int ty) {
        this.dx=this.dx+tx ;
        this.dy=this.dy+ty ;
    }
    public double magnitude() {
        return Math.sqrt(dx*dx+dy*dy) ;
    }
}
public class OOP014 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in) ;
        int n = Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            int dx = sc.nextInt() ;
            int dy = sc.nextInt() ;
            Vector2D v = new Vector2D(dx, dy) ;
            v.translate(-2, 3);
            System.out.printf("%.3f\n", v.magnitude()) ;
        }

    }
    
}
