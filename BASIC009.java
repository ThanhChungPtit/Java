import java.util.Scanner;
public class BASIC009 {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in) ;
        int n=var.nextInt() ;
        for(int i=0 ; i<n ; i++) {
            long x=var.nextInt() ;
            long y=var.nextInt() ;
            if (x==0 || y==0) {
                System.out.println(0);
            }
            else {
                if(x>0 && y>0) {System.err.println(1); }
                else if (x<0 && y>0) {System.out.println(2);}
                else if(x<0 && y<0) {System.out.println(3);}
                else {System.out.println(4);}
        } }
    }
}
