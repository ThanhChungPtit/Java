import java.util.Scanner ;
class NotJavaFileException extends Exception {
    public NotJavaFileException(String m) {
        super(m) ;
    }
}
public class EXCEPTION002 {
    public static void Check (String str) throws NotJavaFileException{
        if(str==null ||str.isEmpty()) {
            throw new NotJavaFileException("-1") ;
        }
        if(!str.contains(".java")) {
            System.out.println("0") ;
        }
        else {System.out.println("1") ;}

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = Integer.parseInt(sc.nextLine().trim()) ;
        while(t-- >0) {
            String input = sc.nextLine();
            if(input.equals("<trống>")) input="" ;
            try {
                Check(input) ;
            } catch (NotJavaFileException e){
                System.out.println("Not java file exception.Mark is "+e.getMessage()) ;
            }

        }
    }
    
}
