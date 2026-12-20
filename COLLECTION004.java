import java.util.LinkedHashMap;
class Product {
    private String name ;
    private int quantity ;
    private int unitPrice ;
    public Product(String name, int quantity, int unitPrice) {
        this.name=name ;
        this.quantity= quantity ;
        this.unitPrice=unitPrice ;
    }
    public String getName() {
        return name ;
    }
    public int getUnitPrice() {
        return unitPrice ;
    }
    public int getPrice() {
        return quantity*unitPrice ;
    }
    public int getQuantity() {
        return quantity ;
    }
    public void Display() {
        System.out.println("Product: "+name+" has quantity "+getQuantity()+" with price: "+getPrice()) ;
    }
    public void giam(int quantity) {
        if(this.quantity>=quantity) {
            this.quantity-=quantity ;
        }
    }
}

class Warehouse {
    private LinkedHashMap<String, Product> productList ;
    public Warehouse() {
        productList = new LinkedHashMap<String, Product>() ;
    }
    public void importProduct(Product p) {
        productList.put(p.getName(),p) ;
    }
    public boolean checkStock(String name) {
        if(productList.containsKey(name)) {
            return true ;
        }
        return false ;
    }
    public void removeProduct(String name, int quantity) {
        if(checkStock(name)) {
            this.productList.get(name).giam(quantity) ; }
        else {
            System.out.println("Product not found") ;
        }
    }
    public void decreaseQuantityWarehouseByOne() {
        for(String name: productList.keySet()) {
            if(checkStock(name)) {
                this.productList.get(name).giam(1) ; }
            }
        }
    public void takeFromItemToWarehouse(String name, int quantity) {
        if(checkStock(name)) {
            if(quantity>productList.get(name).getQuantity()) {
                int newQuantity = productList.get(name).getQuantity()*2 ;
                Product newProduct = new Product(name, newQuantity, productList.get(name).getUnitPrice()) ;
                productList.put(name, newProduct) ;
            }
            else {
                int newQuantity = productList.get(name).getQuantity()+quantity ; ;
                Product newProduct = new Product(name, newQuantity, productList.get(name).getUnitPrice()) ;
                productList.put(name, newProduct) ;

            }
        }
    }
    public void Display() {
        for(String name: productList.keySet()) {
            productList.get(name).Display();
        }
    }
    
}
public class COLLECTION004 {
    public static void main(String[] args) {
        Warehouse w = new Warehouse() ;
        Product milk = new Product("milk", 4 , 2) ;
        w.importProduct(milk) ;
        Product buttermilk = new Product("buttermilk",10,2) ;
        w.importProduct(buttermilk);
        w.Display();
        w.removeProduct("milk", 1);
        w.removeProduct("buttermilk", 3);
        w.Display();
        w.decreaseQuantityWarehouseByOne() ;
        w.Display();
        w.takeFromItemToWarehouse("milk", 5);
        w.takeFromItemToWarehouse("buttermilk", 1);
        w.Display();

    }
    
}
