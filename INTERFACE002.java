import java.util.Scanner ;
import java.util.LinkedList ;
interface Moveable{
    void move(int dx, int dy) ;
}

class Organism implements Moveable {
    private int x ;
    private int y ;

    public Organism(int x, int y) {
        this.x=x ;
        this.y=y ;
    }

    public String toString() {
        return String.format("x:%d;y:%d",x,y) ;
    }
    public void move(int dx, int dy) {
        this.x+=dx ;
        this.y+=dy ;
    }
}

class Herd {
    private LinkedList<Organism> organisms ;

    public Herd() {
        this.organisms = new LinkedList<>() ;
    }
    public void addOrganism(Organism o) {
        this.organisms.add(o) ;
    }
    public void move(int dx, int dy) {
        for(Organism o : organisms) {
            o.move(dx,dy) ;
        }
    }
    public String toString() {
        StringBuilder sb = new StringBuilder() ;
        for(Organism o : organisms) {
            sb.append(o.toString()).append("\n") ;
        }
        return sb.toString() ;
    }
}
public class INTERFACE002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int n =Integer.parseInt(sc.nextLine()) ;
        while(n-- >0) {
            int x = sc.nextInt() ;
            int y = sc.nextInt() ;
            sc.nextLine() ;
            Organism o = new Organism(x,y) ;
            o.move(1,1) ;
            System.out.println(o.toString()) ;
        }
    }
    
}
