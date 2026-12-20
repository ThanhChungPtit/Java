import java.math.*;
class Money {
    private int euros ;
    private int cents ;
    private double value ;

    public Money(int euro, int cents) {
        this.euros=euro ;
        this.cents=cents ;
        this.value = euros + cents / 100.0 ;
    }
    public double getValue() {
        return value ;
    }

    public String toString() {
        return String.format("%.2fe", this.value) ;
    }
    public Money plus(Money added) {
        double sum = this.value + added.value ;
        int euro = (int) sum ;
        int cent = (int) (((sum-euro)*100)+0.01) ;
        return new Money(euro, cent) ;
    }
    public boolean lessThan(Money compared) {
        return this.value < compared.value ;
    }
    public Money minus(Money Minus ) {
        double diff = this.value - Minus.value ;
        int euro = (int) diff ;
        int cent = (int)((diff-euro)*100) ;
        return new Money(euro, cent) ;
    }
}

public class OOP016 {
    public static void main(String[] args) {
        Money a = new Money(10,8) ;
        Money b = new Money(5,5) ;
        System.out.println(a.toString()) ;
        System.out.println(b.toString()) ;
        Money c = a.plus(b) ;
        System.out.println(c.toString());

        Money u = new Money(10,0) ;
        Money y = new Money(3,0) ;
        Money w = new Money(5,0) ;
        System.out.println(u.lessThan(y)) ;
        System.out.println(y.lessThan(w));

        Money m = new Money(10,0) ;
        Money n= new Money(3,50) ;
        System.out.println(m.toString());
        System.out.println(n.toString());
        Money o = m.minus(n) ;
        System.out.println(o.toString());
        System.out.println("0.00e");
    }
    
}
