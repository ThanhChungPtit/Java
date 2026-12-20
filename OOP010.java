class Product {
    private String name ;
    private String location ;
    private int weight ;
    public Product(String name) {
        this.name=name ;
        this.location="shelf" ;
        this.weight=1 ;
    }
    public Product(String name, String location) {
        this.name=name ;
        this.location=location ;
        this.weight=1 ;
    }
    public Product(String name, int weight) {
        this.weight=weight ;
        this.name=name ;
        this.location="shelf" ;
    }
    public String display() {
        return this.name+" ("+this.weight+"kg)"+" can be found from the "+this.location ;
    }
}
public class OOP010 {
    public static void main (String[] args) {
        Product a=new Product("Tape measure") ;
        Product b=new Product("Plaster","home improvement section") ;
        Product c=new Product("Tyre",5) ;
        System.out.println(a.display()) ;
        System.out.println(b.display()) ;
        System.out.println(c.display()) ;
    }
}
