import java.util.Scanner ;
public class GENERIC002 {
    public static <T> int findFirstMatch (T[]array,T target) {
        for(int i=0 ; i<array.length ; i++) {
            if(array[i].equals(target)) {
                return i ;
            }
        }
        return -1 ;
}
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        int n = Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            String input = sc.nextLine() ;
            String[] parts = input.trim().split("\\|") ;
            String[] arrays = parts[0].trim().split("\\s+") ;
            String target = parts[1].trim() ;
            System.out.println(findFirstMatch(arrays, target)) ;
        }

    }
    
}
