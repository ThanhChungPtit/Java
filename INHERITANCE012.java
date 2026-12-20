import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
class Employee {
    private String name ;
    private double salary ;

    public Employee(String name, double salary) {
        this.name=name ;
        this.salary=salary ;
    }

    public String getName() {
        return name ;
    }
    public void setName(String name) { this.name = name; }

    public double getSalary() {
        return salary ;
    }
    public void setSalary(double salary) { this.salary = salary; }

    public String getInfo() {
        return name+"-"+salary ;
    }
    public double calculateSalary() {
        return salary ;
    }
     }


class FullTimeEmployee extends Employee{
    private double bonus ;
    public FullTimeEmployee(String name, double salary, double bonus) {
        super(name,salary) ;
        this.bonus=bonus ;
    }


    @Override
    public double calculateSalary() {
        return super.calculateSalary()+bonus;
    }
    @Override
    public String getInfo() {
        String ans="Loại: FullTime\n"+
        String.format("Họ tên: %s\n",super.getName())+
        String.format("Lương cơ bản: %.1f\n",super.getSalary())+
        String.format("Thưởng: %.1f\n",this.bonus)+
        String.format("=> Lương thực nhận: %.1f",this.calculateSalary()) ;
        return ans ;
    }
}
class PartTimeEmployee extends Employee{
    private int hoursWorked ;
    private double hourlyRate ;

    public PartTimeEmployee(String name,int hoursWorked,double hourlyRate) {
        super(name,0) ;
        this.hoursWorked=hoursWorked ;
        this.hourlyRate=hourlyRate ;
    }
    @Override
    public double calculateSalary() {
        return hourlyRate*hoursWorked ;
    }
    @Override
    public String getInfo() {
        String ans="Loại: PartTime\n"+
        String.format("Họ tên: %s\n",super.getName())+
        String.format("Số giờ làm việc: %d giờ\n",this.hoursWorked)+
        String.format("Tiền công mỗi giờ: %.1f\n",this.hourlyRate)+
        String.format("=>Lương thực nhận: %.1f",this.calculateSalary()) ;
        return ans ;
    }
    
}
public class INHERITANCE012  {
    public static void main (String[] args) {
        System.out.println("--- Thông tin nhân viên ---");
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        if (type.equals("FullTime")) {
            String name = sc.nextLine();
            double salary = sc.nextDouble();
            double bonus = sc.nextDouble();
            FullTimeEmployee emp = new FullTimeEmployee(name, salary, bonus);
            System.out.println(emp.getInfo());
        }
        else if (type.equals("PartTime")) {
            String name = sc.nextLine();
            int hoursWorked = sc.nextInt();
            double hourlyRate = sc.nextDouble();
            PartTimeEmployee emp = new PartTimeEmployee(name, hoursWorked, hourlyRate);
            System.out.println(emp.getInfo());
        }
        System.out.println();
        sc.nextLine();
        String type1 = sc.nextLine();
        if (type1.equals("FullTime")) {
            String name = sc.nextLine();
            double salary = sc.nextDouble();
            double bonus = sc.nextDouble();
            FullTimeEmployee emp = new FullTimeEmployee(name, salary, bonus);
            System.out.println(emp.getInfo());
        }
        else if (type1.equals("PartTime")) {
            String name = sc.nextLine();
            int hoursWorked = sc.nextInt();
            double hourlyRate = sc.nextDouble();
            PartTimeEmployee emp = new PartTimeEmployee(name, hoursWorked, hourlyRate);
            System.out.println(emp.getInfo());
        }
   }
}
