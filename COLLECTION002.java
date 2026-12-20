import java.util.HashMap;
class product {
    private String name ;
    private int price ;
    private int stock ;
    public product(String name, int price, int stock ) {
        this.name=name ;
        this.price=price ;
        this.stock=stock ;
    }
    public String getName() {
        return name ;
    }
    public int getPrice() {
        return price ;
    }
    public int getStock() {
        return stock ;
    }
    public void setStock(int stock) {
        this.stock=stock ;
    }
}
class Warehouse {
    private HashMap<String, Integer> inventory ;

    public Warehouse() {
        inventory = new HashMap<>() ;
    }
    public void addProduct(product p) {
        inventory.put(p.getName(), p.getStock()) ;
    }
    public int Stock(String name) {
        return inventory.get(name) ; 
    }
    public String take(String name) {
            if(inventory.get(name)>0) {
                inventory.put(name, inventory.get(name)-1);
                return "taking "+name+" true" ;
            }
            else {
                return "taking "+name+" false" ;
            }
        }
    public void Display() {
        System.out.println("stock:");
        for(String name: inventory.keySet()) {
            if(name.equals("coffee"))
               System.out.println(name+":  "+inventory.get(name)) ;
            else {
               System.out.println(name+": "+inventory.get(name)) ;
            }
        }
    }
}
public class COLLECTION002 {
    public static void main (String[] args) {
        Warehouse w= new Warehouse() ;
        product coffee = new product("coffee",5,1) ;
        product sugar = new product("sugar",2,0) ;
        w.addProduct(coffee);
        w.addProduct(sugar);
        w.Display();
        System.out.println(w.take("coffee")) ;
        System.out.println(w.take("coffee")) ;
        System.out.println(w.take("sugar")) ;
        w.Display();
        



    }
    
}
