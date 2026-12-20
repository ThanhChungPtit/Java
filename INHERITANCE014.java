import java.util.ArrayList;
import java.util.Scanner ;
class Vehicle {
    private double price ;
    private String type ;
    public Vehicle(double price, String type) {
        this.price=price ;
        this.type=type ;
    }
    public double calculateTax() {
        return 0.0 ;
    }
    public double getPrice() {
        return price ;
    }
    public String getType () {
        return type ;
    }
}
class Car extends Vehicle {
    private int numberOfSeats ;
    public Car(double price, int numberOfSeats, String type) {
        super(price, type)  ;
        this.numberOfSeats=numberOfSeats ;
    }
    public String getType() {
        return super.getType() ;
    }
    public double getPrice() {
        return super.getPrice() ;
    }
    public double calculateTax() {
        return super.getPrice()*0.05 ;
    }
    public void display() {
        String buffer = String.format("%s - Giá: %.2f, Số ghế: %d, Thuế: %.2f",this.getType(), super.getPrice(), this.numberOfSeats, this.calculateTax()) ;
        System.out.println(buffer) ;
    }
}
class Truck extends Vehicle {
    private double loadCapacity ;
    public Truck(double price, double loadCapacity, String type) {
        super(price, type) ;
        this.loadCapacity=loadCapacity ;
    }
    public String getType() {
        return super.getType() ;
    }
    public double getloadCapacity() {
        return loadCapacity ;
    }
    public double calculateTax() {
        return super.getPrice()*0.1 + this.loadCapacity*1000 ;
    }
    public void display() {
        String buffer = String.format("%s - Giá: %.2f, Tải trọng: %.2f tấn, Thuế: %.2f",this.getType(), super.getPrice(), this.getloadCapacity(), this.calculateTax()) ;
        System.out.println(buffer) ;
    }
}
public class INHERITANCE014{
    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles = new ArrayList<>() ;
        Scanner sc =new Scanner(System.in) ;
        int t=sc.nextInt() ;
        sc.nextLine();
        System.out.println("Danh sách phương tiện và thuế:") ;
        for(int i=0 ; i<t ; i++) {
            String type = sc.next() ;
            double price =sc.nextDouble() ;
            if(type.equals("Car")) {
                int numberOfSeats = sc.nextInt() ;
                sc.nextLine() ;
                Car car = new Car(price, numberOfSeats, type) ;
                car.display();
                vehicles.add(car) ;
            }
            else if(type.equals("Truck")) {
                double loadCapacity = sc.nextDouble() ;
                sc.nextLine();
                Truck truck = new Truck(price, loadCapacity, type) ;
                truck.display() ;
                vehicles.add(truck) ;
            }
        }
          double sumTax=0 ;
        for (Vehicle vehicle : vehicles) {
            sumTax += vehicle.calculateTax() ;
        }
        System.out.printf("Tổng thuế phải đóng: %.2f", sumTax) ;
    }
}