import java.util.Scanner ;

class Teacher{
    private String name ;
    private double baseSalary ;


    public Teacher(String name, double baseSalary ) {
        this.name=name ;
        this.baseSalary=baseSalary ;
    }
    public String getName() {
        return name ;
    }
    public void setName(String name) {
        this.name=name ;
    }
    public double getBaseSalary() {
        return baseSalary ;
    }
    public void setBaseSalary(double salary) {
        this.baseSalary=salary ;
    }
    public String getInFo() {
        return name+"-"+baseSalary ;
    }
    public double calculateSalary() {
        return baseSalary ;
    }
}

class PermanentLecturer extends Teacher{
    private double researchAllowance ;
    public PermanentLecturer(String name, double baseSalary, double researchAllowance) {
        super(name,baseSalary) ;
        this.researchAllowance=researchAllowance ;
    }

    public double calculateSalary() {
        return super.getBaseSalary()+researchAllowance ;
    }

    public String getInFo() {
        String ans="Loại giảng viên: Permanent\n"+
        String.format("Họ tên: %s\n",super.getName())+
        String.format("Lương thực nhận: %.1f",this.calculateSalary());
        return ans ;
    }
}

class VisitingLecturer extends Teacher{
    private int teachingHours ;
    private double paymentPerHour ;
    public VisitingLecturer(String name, int teachingHours, double paymentPerHour) {
        super(name,0) ;
        this.teachingHours=teachingHours ;
        this.paymentPerHour=paymentPerHour ;
    }
    public double calculateSalary() {
        return teachingHours*paymentPerHour ;
    }
    public String getInFo() {
        String ans="Loại giảng viên: Visiting\n"+
        String.format("Họ tên: %s\n",super.getName())+
        String.format("Lương thực nhận: %.1f",this.calculateSalary()) ;
        return ans ;
    }


}
public class INHERITANCE013{
    public static void main (String[] args) {
        System.out.println("--- Thông tin giảng viên ---") ;
        Scanner sc=new Scanner(System.in) ;
        String typeTeacher=sc.nextLine() ;
        if(typeTeacher.equals("PermanentLecturer")) {
            String name=sc.nextLine() ;
            double baseSalary=sc.nextDouble() ;
            double researchAllowance=sc.nextDouble() ;
            PermanentLecturer gv1=new PermanentLecturer(name,baseSalary,researchAllowance) ;
            System.out.println(gv1.getInFo()) ;
        }
        else if(typeTeacher.equals("VisitingLecturer")) {
            String name=sc.nextLine() ;
            int teachingHours=sc.nextInt() ;
            double paymentPerHour=sc.nextDouble() ;
            VisitingLecturer gv1=new VisitingLecturer(name,teachingHours,paymentPerHour) ;
             System.out.println(gv1.getInFo()) ;
        }
        sc.nextLine() ;
        String typeTeacher1=sc.nextLine() ;
        if(typeTeacher1.equals("PermanentLecturer")) {
            String name=sc.nextLine() ;
            double baseSalary=sc.nextDouble() ;
            double researchAllowance=sc.nextDouble() ;
            PermanentLecturer gv2=new PermanentLecturer(name,baseSalary,researchAllowance) ;
            System.out.println(gv2.getInFo()) ;
        }
        else if(typeTeacher1.equals("VisitingLecturer")) {
            String name=sc.nextLine() ;
            int teachingHours=sc.nextInt() ;
            double paymentPerHour=sc.nextDouble() ;
            VisitingLecturer gv2=new VisitingLecturer(name,teachingHours,paymentPerHour) ;
            System.out.println(gv2.getInFo()) ;
        }


    }
}