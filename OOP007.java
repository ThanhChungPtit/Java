import java.util.Scanner ;

class HanhTinh {
    private double khoiluong ;
    private double banKinh ;
    public static final double G = 6.67300e-11;
    public static final double G_EARTH = (5.976e24 * G) / (6.37814e6 * 6.37814e6);

    public HanhTinh(double khoiluong, double bankinh) {
        this.khoiluong=khoiluong ;
        this.banKinh=bankinh ;
    }
    public double TrongLucBeMat() {
        return this.khoiluong*G/(this.banKinh*this.banKinh) ;
    }
    public double KhoiLuongBeMat(double M) {
        return (M / G_EARTH) * this.TrongLucBeMat() ;
    }

}
public class OOP007 {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in) ;
        String ten = sc.nextLine().trim();
                
                // Dòng 2: Đọc khối lượng hành tinh (Double.parseDouble tự nhận diện được ký pháp e+24)
        double m = Double.parseDouble(sc.nextLine().trim());
                
                // Dòng 3: Đọc bán kính hành tinh
        double r = Double.parseDouble(sc.nextLine().trim());
        double M = Double.parseDouble(sc.nextLine().trim()) ;
        HanhTinh h = new HanhTinh(m, r) ;
        System.out.printf("Your weight on %s is %.2f\n", ten, h.KhoiLuongBeMat(M)) ;
        sc.close();


    }
    
}
