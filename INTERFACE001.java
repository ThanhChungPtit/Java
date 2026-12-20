interface Packable {
    double weight() ;
    String toString() ;
}
class Book implements Packable {
    private String author ;
    private String name ;
    private double weight ;

    public Book(String author, String name, double weight) {
        this.author = author ;
        this.name=name ;
        this.weight=weight ;
    }
    public double weight() {
        return this.weight ;
    }
    public String toString() {
        return String.format("%s: %s",this.author, this.name) ;
    }
}

class CD implements Packable {
    private String artist ;
    private String name ;
    private int publicationYear ;

    public CD(String artist, String name, int Year) {
        this.artist = artist ;
        this.name = name ;
        this.publicationYear = Year ;
    }
    public double weight() {
        return 0.1 ;
    }
    public String toString() {
        return String.format("%s: %s (%d)", this.artist, this.name, this.publicationYear) ;
    }
}
public class INTERFACE001 {
    public static void main(String[] args) {
        Book book = new Book("Fyodor Dostoevsky", "Crime and Punishment", 2.0);
        System.out.println(book.toString()) ;
        Book book2 = new Book("Robert Martin","Clean Code",1.0) ;
        System.out.println(book2.toString()) ;
        Book book3 = new Book("Kent Beck","Test Driven Development",0.5) ;
        System.out.println(book3.toString()) ;
        CD cd = new CD("Pink Floyd", "Dark Side of the Moon", 1973);
        System.out.println(cd.toString());
        CD cd2 = new CD("Wigwam","Nuclear Nightclub",1975) ;
        System.out.println(cd2.toString());
        CD cd3 = new CD("Rendezvous Park","Closer to Being Here",2012) ;
        System.out.println(cd3.toString());
    }
    
}
