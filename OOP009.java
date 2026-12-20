import java.util.LinkedList ;
import java.util.Scanner ;

class Student {
    private String name ;
    private int age ;
    static int numberOfStudent=0 ;
    public Student(String name, int age) {
        this.name=name ;
        this.age=age ;
    }
    public int getAge() {
        return age ;
    }
    public String display() {
        return name ;

    }
}
public class OOP009 {
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in) ;
        int numberOfStudent=0 ;
        LinkedList<Student> list = new LinkedList<>() ;
        while(sc.hasNextLine()) {
            String name=sc.nextLine().trim() ;
            // Nếu dòng tên bị rỗng (do user ấn enter thừa ở cuối), thoát vòng lặp
            if (name.isEmpty()) {
                break;
            }
            if (sc.hasNextLine()) {
                String ageInput = sc.nextLine().trim();
                try {
                    int age = Integer.parseInt(ageInput); // Chuyển chuỗi thành số
                    Student st = new Student(name, age);
                    numberOfStudent++;
                    list.add(st);
                } catch (NumberFormatException e) {
                    // Xử lý trường hợp nhập tuổi không phải là số hợp lệ
                    System.out.println("Dữ liệu tuổi không hợp lệ!");
                    break;
                }
            }
            
        }
        for(Student x:list) {
            if(x.getAge()>=18) {
                System.out.println(x.display()) ;
            }
        }
        System.out.println(numberOfStudent) ;
        sc.close();
        

    }
}