import java.util.Scanner ;

public class STRING002 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        int n = sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<n ; i++) {
            String parent = sc.nextLine() ;
            String child = sc.nextLine() ;
            System.out.println(parent.contains(child)) ;

        }
    }
    
}
