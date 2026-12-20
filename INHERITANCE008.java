import java.util.Scanner;
class Person {
    private String name;
    private String address;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }
    @Override
    public String toString() {
        return name + " - " + address;
    }
}

class Student extends Person {
    private int credits; 

    public Student(String name, String address) {
        super(name, address);
    }

    public void study() {
        this.credits += 1;
    }

    public int credits() {
        return this.credits;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

public class INHERITANCE008 {
    public static void main(String[] args) {
        Student student = new Student("Ollie", "6381 Hollywood Blvd. Los Angeles 90028");

        // Dòng 1: In ra thông tin sinh viên sử dụng phương thức toString()
        System.out.println(student.toString());

        // Dòng 2: In số tín chỉ trước khi học
        System.out.println("Study credits " + student.credits());
        
        // Sinh viên học bài
        student.study();
        
        // Dòng 3: In số tín chỉ sau khi học
        System.out.println("Study credits " + student.credits());
    }
}