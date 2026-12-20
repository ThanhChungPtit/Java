import java.util.ArrayList;
import java.util.HashMap;
import java.util.List ;
import java.util.LinkedHashMap;
class Product {
    private String product ;
    private int price ;
    private int stock ;
    public Product(String product, int price, int stock) {
        this.product=product ;
        this.price=price ;
        this.stock=stock ;
    }
    public String getName() {
        return product ;
    }
    public int getPrice() {
        return price ;
    }
    public int getStock() {
        return stock ;
    } 
    public String displayInfo() {
        String ans=String.format("%s: %d",this.getName(),this.getPrice()) ;
        return ans ;
    }
}
class Warehouse {
    private LinkedHashMap<String ,Product> listProduct ;
    public Warehouse() {
        this.listProduct=new LinkedHashMap<>() ;
    }
    public void addProduct(Product sp) {
        listProduct.putIfAbsent(sp.getName(), sp) ;
    }
    public void printInFo() {
        for(String x: listProduct.keySet()) {
            if(listProduct.get(x).getStock()!=0) {
                System.out.println(listProduct.get(x).displayInfo()) ;
            }
            else System.out.printf("%s: -99",listProduct.get(x).getName()) ;
        }
    }
}
public class COLLECTION001 {
    public static void main(String[] args) {
        Warehouse nhakho=new Warehouse() ;
        Product milk=new Product("milk",3,10) ;
        nhakho.addProduct(milk);
        Product coffee=new Product("coffee",5,7) ;
        nhakho.addProduct(coffee);
        Product sugar=new Product("sugar",8,0) ;
        nhakho.addProduct(sugar);
        System.out.println("prices:") ;
        nhakho.printInFo();

        
    }
}