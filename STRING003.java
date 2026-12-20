import java.util.Scanner ;

public class STRING003 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        int n = sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<n ; i++) {
            String parent = sc.nextLine() ;
            String child = sc.nextLine() ;
            String lower1= parent.toLowerCase() ;
            String lower2= child.toLowerCase() ;
            System.out.println(lower1.equals(lower2)) ;

        }
    }
    
}
