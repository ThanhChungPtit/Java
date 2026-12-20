
import java.util.*;

class employee {
    private String name ;
    private double salary ;
    private String department ;
    private String email ;
    private int age;
    public employee(String name, double salary, String department, String email, int age) {
        this.name=name ;
        this.salary=salary ;
        this.department=department ;
        this.email=email ;
        this.age=age ;
    }
    public double getSalary() {
        return salary ;
    }
    public String getName() {
        return name ;
    }
    public String getDepartment() {
        return department ;
    }
    public String getEmail() {
        return email ;
    }
    public int getAge() {
        return age ;
    }

}
public class OOP018 {
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in) ;
        int n=sc.nextInt() ;
        sc.nextLine() ;
        Map<String,List<employee>> deptMap=new HashMap<>() ;
        for(int i=0 ; i<n ; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\\s+");
            String name=parts[0] ;
            double salary=Double.parseDouble(parts[1]) ;
            String department=parts[2] ;
            String email="n/a" ;
            int age=-1 ;
            if(parts.length==4) {
                if(parts[3].contains("@")) {
                    email=parts[3] ;
                }
                else {
                    age=Integer.parseInt(parts[3]) ;
                }
            }
            else if(parts.length==5) {
                email=parts[3] ;
                age=Integer.parseInt(parts[4]) ;
            }
            employee nv=new employee(name,salary,department,email,age) ;
            deptMap.putIfAbsent(department,new ArrayList<employee>()) ;
            deptMap.get(department).add(nv) ;

        }
        String bestSalary="" ;
        double MaxAvarage=0.0 ;
        for(String x: deptMap.keySet()) {
            List<employee> cmp=deptMap.get(x) ;
            double sum=0 ;
            for(employee y:cmp) {
                sum+=y.getSalary() ;
            }
            double avg=sum/cmp.size() ;
            if(avg>MaxAvarage) {
                bestSalary=x ;
                MaxAvarage=avg ;
            }
        }
        System.out.println("Highest Average Salary: "+bestSalary) ;
        for(employee x:deptMap.get(bestSalary)) {
            System.out.printf("%s %.2f %s %d\n",x.getName(),x.getSalary(),x.getEmail(),x.getAge()) ;
        }
    }
    
}
