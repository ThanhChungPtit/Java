import java.util.Scanner ;
class Author {
    private String name ;
    private String email ;
    private char gender ;

    public Author(String name, String email, char gender) {
        this.name=name ;
        this.email=email ;
        if(gender=='f' || gender=='m') {
            this.gender=gender ;
        }
        else {
            this.gender='n' ;
        }
    }

    public String getName() {
        return name ;
    }
    public String getEmail() {
        return email ;
    }
    public char getGender() {
        return gender ;
    }

    public String toString() {
        return "Author[name="+this.getName()+", email="+this.getEmail()+", gender="+this.getGender()+"]" ;
    }
}

class Book {
    private String name ;
    private Author author ;
    private double price ;
    private int qty=0 ;

    public Book (String name, Author author, double price, int qty) {
        this.name=name ;
        this.author=author ;
        this.price=price ;
        this.qty=qty ;
    }
    public String getName() {
        return name ;
    }
    public double getPrice() {
        return price ;
    }
    public int getQty() {
        return qty ;
    }

    public String display() {
        return "Book[name="+this.getName()+", "+author.toString()+", price="+this.getPrice()+", qty="+this.getQty()+"]" ;

    }
}
public class OOP012 {
    public static void main (String [] args) {
        Scanner sc=new Scanner(System.in) ;
        int t=sc.nextInt() ;
        sc.nextLine() ;
        for(int i=0 ; i<t ; i++) {
            String Object=sc.nextLine() ;
            if(Object.equals("Book")) {
                String bookName=sc.nextLine() ;
                double price=sc.nextDouble() ;
                int qty=sc.nextInt() ;
                sc.nextLine() ;
                String Object1=sc.nextLine() ;
                String nameAuthor=sc.nextLine() ;
                String email=sc.nextLine() ;
                char gender=sc.next().charAt(0) ;
                sc.nextLine() ;
                Author a=new Author(nameAuthor,email,gender) ;
                Book b=new Book(bookName,a,price,qty) ;
                String end=sc.nextLine() ;
                System.out.println(b.display()) ;
            }
            else if(Object.equals("Author")) {
                String nameAuthor=sc.nextLine() ;
                String email=sc.nextLine() ;
                char gender=sc.next().charAt(0) ;
                sc.nextLine() ;
                Author a=new Author(nameAuthor,email,gender) ;
                String Object1=sc.nextLine() ;
                String bookName=sc.nextLine() ;
                double price=sc.nextDouble() ;
                int qty=sc.nextInt() ;
                sc.nextLine() ;
                Book b=new Book(bookName,a,price,qty) ;
                String end=sc.nextLine() ;
                System.out.println(b.display()) ;


            }
        }


    }
}
