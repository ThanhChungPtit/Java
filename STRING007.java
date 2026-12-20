import java.util.HashSet;
import java.util.Scanner ;
import java.util.Set;
public class STRING007 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        int n = sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<n ; i++) {
            String s = sc.next() ;
            String t = s.toLowerCase() ;
            Set<Character> sets = new HashSet<>() ;
            for(int j=0 ; j<t.length() ; j++) {
                sets.add(t.charAt(j)) ;
            }
            if(sets.size()==26) {
                System.out.println("true") ;
            }
            else {
                System.out.println("false") ;
            }
        }
    }
    
}
