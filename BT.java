import java.util.Scanner ;
class dog {
    private String name ;
    private int age ;
    private String type ;
    private static int OrderNo ;
    public dog(String Name, int age, String Type) {
       this.name=Name ;
       this.age=age ;
       this.type=Type ;
       this.OrderNo++ ;
    }
    public void printout() {
        System.out.println(OrderNo+"--"+name) ;
    }
}
public class BT {
    public static void main (String[] args) {
        dog c=new dog("Viet",22,"Nam Dinh") ;
        c.printout();
        dog d=new dog("HHH",22,"Nam Dinh") ;
        d.printout();
    }
}