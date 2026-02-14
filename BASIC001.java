import java.util.Scanner;

public class BASIC001 {

    public static void main(String[] args) {
        Scanner var1= new Scanner(System.in) ;
        int a=var1.nextInt() ;
        var1.nextLine();//Bỏ xuống dòng
        for(int i=0 ; i<a ; i++) {
            String s=var1.nextLine() ;
            System.out.println(s);
        }
    }
}
