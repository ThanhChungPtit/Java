import java.util.ArrayList ;
class Item {
    private String name ;
    private double price ;
    private double discount ;
    
    public Item(String name, double price, double discount) {
        this.name=name ;
        this.discount=discount ;
        this.price=price ;
    }
    public double getPrice() {
        return price ;
    }
    public double getDiscount() {
        return discount ;
    }
    public String toString() {
        String buffer = String.format("   %s $%.2f (-$%.2f)",name, price, discount) ;
        return buffer ;
    }
}
class Employee {
    private String name ;

    public Employee(String name) {
        this.name=name ;
    }
    public String getName() {
        return name ;
    }
}
class GroceryBill{
    private Employee clerk ;
    private ArrayList<Item> items ;
    private double total ;

    public GroceryBill(Employee clerk) {
        this.clerk=clerk ;
        this.total=0.0 ;
        items = new ArrayList<>() ;
    }
    public void Add(Item i) {
        items.add(i) ;
        total+=i.getPrice() ;
    }
    public double getTotal() {
        return total ;
    }
    public String getClerk() {
        return clerk.getName() ;
    }
    public String toString() {
        String buffer = String.format("items:\n") ;
        for(Item i: items) {
            buffer+=i.toString()+"\n" ;
        }
        buffer+=String.format("total: $%.2f\n",total) ;
        buffer+=String.format("Clerk: %s\n",clerk.getName()) ;
        return buffer ;
    }

}
class DiscountBill extends GroceryBill {
    private double discountAmount ;
    private ArrayList<Item> items ;
    private double subtotal ;
    private double total ;
    public DiscountBill(Employee clerk) {
        super(clerk) ;
        this.items = new ArrayList<>() ;
        this.discountAmount=0.0 ;
        this.total=0.0 ;
        this.subtotal=0.0 ;
    }
    public void Add(Item i) {
        this.items.add(i) ;
        discountAmount+=i.getDiscount() ;
        this.subtotal+=i.getPrice() ;
        this.total+=( i.getPrice()-i.getDiscount() );
    }
    public String toString() {
        String buffer = String.format("items:\n") ;
        for(Item i: items) {
            buffer+=i.toString()+"\n" ;
        }
        buffer+=String.format("sub-total: $%.2f\n",subtotal) ;
        buffer+=String.format("discount: $%.2f\n",discountAmount) ;
        buffer+=String.format("total: $%.2f\n",total) ;
        buffer+=String.format("Clerk: %s\n",super.getClerk()) ;
        return buffer ;
    }

    }
public class INHERITANCE009 {
    public static void main(String [] args) {
        Employee clerk = new Employee("Grocery Bill") ;
        GroceryBill normalBill = new GroceryBill(clerk) ;
        Item item1 = new Item("item 1",2.3,0) ;
        normalBill.Add(item1);
        Item item2 = new Item("item 2", 3.45, 0) ;
        normalBill.Add(item2) ;
        System.out.println(normalBill.toString());

        Employee clerk2 = new Employee("Discount Bill") ;
        GroceryBill discountBill = new DiscountBill(clerk2) ;
        Item item3 = new Item("item 3", 20, 15) ;
        discountBill.Add(item3); 
        Item item4 = new Item("item 4", 40, 35) ;
        discountBill.Add(item4); 
        Item item5 = new Item("item 5", 50, 35) ;
        discountBill.Add(item5); 
        System.out.println(discountBill.toString()) ;

    }
    
}
