import java.util.Scanner ;
import java.util.LinkedList;
class UsedCarException extends Exception {
    public UsedCarException(String vin) {
        super(vin) ;
    }
}
class UsedCar  {
    private String VIN ;
    private String make ;
    private int year ;
    private int mileage ;
    private double price ;

    public UsedCar(String V, String m,int year, int mil, double pri) throws UsedCarException {
        if(V.length()!=4) {
            throw new UsedCarException(V) ;
        }
        if(!(m.equals("Ford") || m.equals("Honda") || m.equals("Toyota") || m.equals("Chrysler"))) {
            throw new UsedCarException(V) ;
        }
        if(year<1990 || year>2014) {
            throw new UsedCarException(V) ;
        }
        if(mil<0 || pri<0) {
            throw new UsedCarException(V) ;
        }
        this.VIN = V ;
        this.year = year ;
        this.make= m ;
        this.mileage = mil ;
        this.price=pri ;
    }
    public String toString() {
        return String.format(
            "UsedCar{vin='%s', make='%s', year=%d, mileage=%d, price=%.1f}",
            VIN, make, year, mileage, price
        );
    }
   
}
public class EXCEPTION003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = Integer.parseInt(sc.nextLine()) ;
        LinkedList<UsedCar> lists = new LinkedList<>() ;
        while(t-- >0) {
            String input = sc.nextLine() ;
            String[] arrays = input.trim().split(",") ;
            String VIN=arrays[0] ;
            String make =arrays[1] ;
            int year = Integer.parseInt(arrays[2]) ;
            int mil= Integer.parseInt(arrays[3]) ;
            double price = Double.parseDouble(arrays[4]) ;
            try {
                UsedCar car = new UsedCar(VIN, make, year, mil, price) ;
                lists.add(car) ;
            } catch (UsedCarException e) {
                System.out.println("Invalid UsedCar: VIN "+e.getMessage()) ;
            }
        }
        System.out.println("List of successfully constructed UsedCar objects:") ;
        if(lists.isEmpty()) {
            System.out.println("No used cars") ;
        }
        else {
            for(UsedCar car:lists) {
                System.out.println(car.toString());
            }
        }
    }
    
}
