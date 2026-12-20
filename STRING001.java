import java.util.Scanner;
class FindIndex {
    private String input ;
    private int index ;

    public FindIndex(String input, int index) {
        this.index=index ;
        this.input=input ;
    }
    public char result() {
        return input.charAt(index) ;
    }
}
public class STRING001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n = sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<n ; i++) {
            String s = sc.next() ;
            int j = sc.nextInt() ;
            FindIndex f = new FindIndex(s, j) ;
            System.out.println("The character at position "+j+" is "+f.result()) ;

        }


    }
    
}
