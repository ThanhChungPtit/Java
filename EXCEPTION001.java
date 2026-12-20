import java.util.Scanner;
class AmountException extends Exception {
    public AmountException(String m) {
        super(m) ;
    }
} 
class Amount {
    private String currency ;
    private int amount ;

    public Amount(String currency, int amount) {
        this.currency=currency ;
        this.amount=amount ;
    }
    public int add(Amount a) throws AmountException {
        if(!this.currency.equals(a.currency)) {
            throw new AmountException("Currency doesn't match") ;
        }
        int sum=this.amount+a.amount ;
        return sum ;

    }
}
public class EXCEPTION001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = Integer.parseInt(sc.nextLine()) ;
        while(t-- >0) {
            String input=sc.nextLine() ;
            String[] arrays = input.trim().split("\\s+") ;
            Amount a= new Amount(arrays[0], Integer.parseInt(arrays[1])) ;
            Amount b= new Amount(arrays[2], Integer.parseInt(arrays[3])) ;
            try {
                System.out.println(a.add(b)) ;
            } catch (AmountException e){
                System.out.println(e.getMessage()) ;
            }
        }

    }
    
}
