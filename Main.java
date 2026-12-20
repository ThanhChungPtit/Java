class Diem {
    private int x;
    private int y;
    
    public Diem(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public String printDiem() {
        return this.x +"," + this.y;
    }
}

class TuGiac {
    private Diem d1;
    private Diem d2;
    private Diem d3;
    private Diem d4;
    
    private Diem[] d = new Diem[4];
    
    public TuGiac(Diem d1, Diem d2, Diem d3, Diem d4) {
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.d4 = d4;
    }
    
    public String printInfo() {
        return  d1.printDiem() + "---" +
                d2.printDiem() + "---" +
                d3.printDiem()+ "---" +
                d4.printDiem();
    }
}

public class Main {
    public static void main(String[] args) {
        Diem d1 = new Diem(0,0);
        Diem d2 = new Diem(1,1);
        Diem d3 = new Diem(1,0);
        Diem d4 = new Diem(0,1);
        
        TuGiac tg = new TuGiac(d1, d2, d3, d4);
        System.out.println(tg.printInfo());
    }
}