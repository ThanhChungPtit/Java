import java.util.Scanner ;

class product {
    private String productID ;
    private String name ;
    private double price ;

    public product(String productID, String name , double price) {
        this.productID=productID ;
        this.name=name ;
        this.price=price ;
    }
    public double getPrice() {
        return price ;
    }
    public String getName() {
        return name ;
    }
    public String getProductID() {
        return productID ;
    }
}
class Order {
    private String orderid ;
    private product Product ;
    private int quantity ;
    public Order(String orderid, product Product, int quantity) {
        this.orderid=orderid ;
        this.Product=Product ;
        this.quantity=quantity ;
    }

    public double calculateTotal() {
        return quantity*Product.getPrice() ;
    }

    public String display() {
        String ans =String.format("Đơn hàng: %s\n",orderid)+
        String.format("Sản phẩm: %s (Mã: %s)\n",Product.getName(),Product.getProductID())+
        String.format("Giá: %.1f\n",Product.getPrice())+
        String.format("Số lượng: %d\n",quantity)+
        String.format("Tổng tiền: %.1f",this.calculateTotal()) ;

        return ans ; }
    }

public class OOP011 {
    public static void main (String[] args) {
        System.out.println("--- Thông tin đơn hàng ---") ;
        Scanner sc=new Scanner(System.in) ;
        String ProductID=sc.nextLine() ;
        String name =sc.nextLine() ;
        double price = sc.nextDouble() ;
        sc.nextLine() ;
        String orderid=sc.nextLine() ;
        int quantity=sc.nextInt() ;
        product pd=new product(ProductID, name, price) ;
        Order od=new Order(orderid, pd, quantity) ;
        System.out.println(od.display()) ;







    }
}