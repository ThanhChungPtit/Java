import java.util.Scanner ;
class Pair<T> {
    private T first ;
    private T second ;

    public Pair(T first, T second) {
        this.first= first ;
        this.second = second ;

    }
    public T getFirst() {
        return first ;
    }
    public T getSecond() {
        return second ;
    }
    public void swap() {
        T temp = first ;
        first = second ;
        second = temp ;
    }
}
public class GENERIC001 {
    private static boolean isNumeric(String str) {
       return str.matches("-?\\d+(\\.\\d+)?") ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n = Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            String input = sc.nextLine() ;
            String [] tokens = input.trim().split("\\s+") ;
            if(tokens.length !=2) {
                System.out.println("Invalid input") ;
                continue ;
            }
            String first = tokens[0] ;
            String second = tokens[1] ;
            if(isNumeric(first) && isNumeric(second)) {
                Pair<Integer> pair = new Pair<>(Integer.parseInt(first), Integer.parseInt(second)) ;
                pair.swap() ;
                System.out.println(pair.getFirst()+" "+pair.getSecond()) ;
            }
            else {
                Pair<String> pair = new Pair<>(first, second) ;
                pair.swap() ;
                System.out.println("'" + pair.getFirst() + "' '" + pair.getSecond() + "'") ;
            }

        }

    }
    
}
