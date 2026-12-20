import java.util.Scanner ;
class NotContainVowelException extends Exception {
    public NotContainVowelException(String m) {
        super(m) ;
    }
}

public class EXCEPTION006 {
    public static void checkVowels(String str) throws NotContainVowelException {
        String lowerStr = str.toLowerCase() ;

        if(lowerStr.contains("a") || lowerStr.contains("e") || lowerStr.contains("i") || lowerStr.contains("o") || lowerStr.contains("u") ) {
            System.out.println("String has vowels") ;
        }
        else {
            throw new NotContainVowelException("String not contain vowels") ;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = Integer.parseInt(sc.nextLine().trim()) ;
        while(t-- >0) {
            String Str = sc.nextLine() ;
            try {
                checkVowels(Str);
            } catch (NotContainVowelException e) {
                System.out.println(e.getMessage());
            }
        }

    }
    
}
