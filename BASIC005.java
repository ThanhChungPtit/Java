import java.util.Scanner;
public class BASIC005 {

    public static void main(String[] args) {
        Scanner var=new Scanner(System.in) ;
        int n=var.nextInt() ;
        for(int i=0 ; i<n ; i++) {
            int a1=var.nextInt() ;
            int a2=var.nextInt() ;
            int a3=var.nextInt() ;
            int a4=var.nextInt() ;
            int a5=var.nextInt() ;
            int sum=a1+a2+a3+a4+a5 ;
            System.out.println(sum);
        }
    }
}