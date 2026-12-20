import java.util.ArrayList;


abstract class Box {
    public abstract void add(Item item) ;
    public abstract boolean isInBox(Item item) ;
}
class BoxWithMaxWeight extends Box{
    private ArrayList<Item> items ;
    private int weight ;

    public BoxWithMaxWeight(int weight) {
        this.weight=weight ;
        items= new ArrayList<Item>() ;
    }
    public void add(Item item) {
        if(item.getWeight()<=weight) {
            items.add(item) ;
            weight-=item.getWeight() ;
        }
    }
    public boolean isInBox(Item item) {
        for (Item i : items) {
           if(i.getName().equals(item.getName())) {
                return true ;
           }
        }
        return false ;
    }
}
class Item {
    private String name ;
    private int weight ;
    public Item(String name, int weight) {
        this.name=name ;
        this.weight=weight ;
    }
    public String getName() {
        return name ;
    }
    public int getWeight() {
        return weight ;
    }
}
public class INHERITANCE002 {
    public static void main(String[] args) {
        Box box = new BoxWithMaxWeight(10) ;
        Item item1 = new Item("Saludo",5) ;
        Item item2 = new Item("Pirkka",5) ;
        Item item3 = new Item("Kopi Luwak",5) ;
        box.add(item1) ;
        box.add(item2) ;
        box.add(item3) ; 
        System.out.println(box.isInBox(item1)) ;
        System.out.println(box.isInBox(item2)) ;
        System.out.println(box.isInBox(item3)) ;

        

    }
}
