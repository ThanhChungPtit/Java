import java.util.Scanner;
class IllegalArgumentException extends Exception {
    public IllegalArgumentException(String m) {
        super(m) ;
    }
}
class OverheatException extends Exception {
    public OverheatException(String m) {
        super(m) ;
    }
}
class Reactor {
    private double temperature ;

    public Reactor(double temp) {
        this.temperature=temp ;
    }
    public String increaseTemperature(double amount) throws IllegalArgumentException, OverheatException {
        if(amount <=0) {
            throw new IllegalArgumentException("Lỗi: Giá trị tăng phải lớn hơn 0.") ;
        }
        if(this.temperature+amount >1000) {
            throw new OverheatException("Lỗi: Vượt quá ngưỡng an toàn! Nhiệt độ nguy hiểm.") ;
        }
        this.temperature+=amount ;
        return String.format("%.1fđộ C",this.temperature) ;
    }


}
public class EXCEPTION007 {
    public static boolean Check(String s) {
       return s.matches("-?\\d+(\\.\\d+)?") ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        double temp = Double.parseDouble(sc.nextLine().trim()) ;
        Reactor r = new Reactor(temp) ;
        while(sc.hasNextLine()) {
            String s=sc.nextLine() ;
            if(!Check(s)) {
                System.out.println("Nhập: "+s+" => Lỗi: Định dạng không hợp lệ.") ;
            }
            else {
                try {
                    double amount = Double.parseDouble(s) ;
                    System.out.println("Nhiệt độ hiện tại: "+r.increaseTemperature(amount)) ;
                } catch(IllegalArgumentException e) {
                    System.out.println("Nhập: "+s+" => "+e.getMessage()) ;
                }
                catch(OverheatException e) {
                    System.out.println("Nhập: "+s+" => "+e.getMessage()) ;
                }
            }

        }
    }
    
}
