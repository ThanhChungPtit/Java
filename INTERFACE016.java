import java.util.Scanner ;
import java.util.LinkedList;
interface Callable {
    void call() ;
}
interface Browsable {
    void browse() ;
}
class Smartphone implements Callable, Browsable {
    private LinkedList<String> numbers ;
    private LinkedList<String> urls ;

    public Smartphone() {
        this.numbers = new LinkedList<>() ;
        this.urls = new LinkedList<>() ;
    }
    public void addNumber(String Number) {
        this.numbers.add(Number) ;
    }
    public void addUrl(String Url) {
        this.urls.add(Url) ;
    }
    public void call() {
        for(String number : numbers) {
            boolean valid = true ;
            for(char c : number.toCharArray()) {
                if(!Character.isDigit(c)) {
                    System.out.println("Invalid number!") ;
                    valid = false ;
                    break ;
                }
            }
            if(valid) {
                System.out.println("Calling... " + number) ;
            }
        }
    }

    public void browse() {
        for(String url : urls) {
            boolean valid = true ;
            for(char c : url.toCharArray()) {
                if(Character.isDigit(c)) {
                    System.out.println("Invalid URL!");
                    valid = false ;
                    break ;
                }
            }
            if(valid) {
                System.out.println("Browsing: "+url+"!") ;
            }
        }
    }
}
public class INTERFACE016 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        int n = Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            Smartphone phone = new Smartphone() ;
            String numbers = sc.nextLine() ;
            String urls = sc.nextLine() ;
            String[] numbersArr = numbers.split("\\s+") ;
            String[] urlsArr = urls.split("\\s+") ;
            for(String number : numbersArr) {
                phone.addNumber(number) ;
            }
            for(String url : urlsArr) {
                phone.addUrl(url) ;
            }
            phone.call() ;
            phone.browse() ;
        }

    }
    
}
