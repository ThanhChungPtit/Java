import java.util.Scanner;
import java.math.*;
class Point {
    private int x ;
    private int y ;
    public Point(int x, int y) {
        this.x = x ;
        this.y = y ;
    }
    public int getX() {
        return x ;
    }
    public int getY() {
        return y ;
    }
    public void setX(int x) {
        this.x=x ;
    }
    public void setY(int y) {
        this.y=y ;
    }
    public void move(int dx, int dy) {
        this.x+=dx ;
        this.y+=dy ;
    }
    public double distanceTo(Point p) {
        int dx = p.getX() - this.x ;
        int dy = p.getY() - this.y ;
        return Math.sqrt(dx*dx+dy*dy) ;
    }
}
public class OOP004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt() ;
        for(int i=0 ; i<n ; i++) {
            int x1 = sc.nextInt() ;
            int y1 = sc.nextInt() ;
            Point A = new Point(x1, y1) ;
            int x2 = sc.nextInt() ;
            int y2=sc.nextInt() ;
            Point B = new Point(x2, y2) ;
            A.move(1, 1);
            System.out.printf("%.2f\n",A.distanceTo(B)) ;
        }

    }
    
}
