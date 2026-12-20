import java.util.Scanner ;


interface TacoBox {
    int tacoRemaining() ;
    void eat() ;
}

class TripleTacoBox implements TacoBox{
    private int tacos ;
    public TripleTacoBox() {
        this.tacos=3 ;
    }

    public int tacoRemaining() {
        return tacos ;
    }
    public void eat() {
        if(tacos>0) {
            tacos=tacos-1 ;
        }
    }
}

class CustomTacosBox implements TacoBox {
    private int tacos ;
    public CustomTacosBox(int tacos) {
        this.tacos=tacos ;
    }
    public int tacoRemaining() {
        return tacos ;
    }

    public void eat() {
        if(tacos>0) {
            tacos=tacos-1 ;
        }
    }


}
public class INTERFACE003 {
    public static void main (String[] args) {
        TripleTacoBox a=new TripleTacoBox() ;
        a.eat();
        a.eat();
        System.out.println("Triple taco boxes left: "+a.tacoRemaining()) ;
        CustomTacosBox b=new CustomTacosBox(8) ;
        b.eat();
        System.out.println("Custom taco boxes left: "+b.tacoRemaining()) ;


    }
}
