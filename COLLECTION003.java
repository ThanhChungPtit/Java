import java.util.Scanner; 
import java.util.LinkedHashMap;


class product {
    private String Product ;
    private int price ;
    private int stock ;
    public product(String Product, int price, int stock) {
        this.Product=Product ;
        this.price=price ;
        this.stock=stock ;
    }
    public int getPrice() {
        return price ;
    }
    public String getProduct() {
        return Product ;
    }
    public int getStock() {
        return stock ;
    }
    public void giam() {
        this.stock-- ;
    }

}
class warehouse {
    private LinkedHashMap<String,product> list ;

    public warehouse() {
        this.list=new LinkedHashMap<>() ;
    }
    public void AddProduct(product sp) {
        list.putIfAbsent(sp.getProduct(), sp) ;

    }
    public void Take(String name) {
        if(list.get(name).getStock()>0) {
            list.get(name).giam();
        }
    }
    public void displayInfo() {
        for(String x:list.keySet()) {
            if(list.get(x).getStock()>0) {
                System.out.println(x) ;
            }
        }
    }


}
public class COLLECTION003 {
    public static void main (String[] args) {
        warehouse w=new warehouse() ;
        product p=new product("yogurt",2,20) ;
        product p1=new product("coffee",5,6) ;
        product p2=new product("milk",3,10) ;
        product p3=new product("buttermilk",2,2) ;
        w.AddProduct(p);
        w.AddProduct(p1);
        w.AddProduct(p2);
        w.AddProduct(p3);
        w.Take("buttermilk") ;
        w.Take("milk") ;
        w.Take(("buttermilk")) ;
        w.displayInfo();



    }
}