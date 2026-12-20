import java.util.Scanner ;
public class STRING009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        if(!sc.hasNextInt()) return ;
        int n = Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            String s = sc.nextLine() ;
            StringBuilder res = new StringBuilder() ;
            for(int i =1 ; i<=s.length() ; i++) {
                res.append(s.substring(0,i)) ;
            }
            System.out.println(res.toString()) ;
        }
    }
    
}
