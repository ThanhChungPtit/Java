
import java.util.Scanner ;
class Dog {
    private String name ;
    private String breed ;
    private int age ;
    public Dog(String name, String breed, int age) {
        this.name=name ;
        this.breed=breed ;
        this.age=age ;
    }
    public String getName() {
        return name ;
    }
    public String getBreed() {
        return breed ;
    }
    public int getAge() {
        return age ;
    }
    public String display() {
        return "Name:"+this.name+"--Breed:"+this.getBreed()+"--Age:"+this.getAge() ;
    }


}
public class OOP001 {
    public static void main(String[] args) {
    Dog d=new Dog("Micky","Husky",12) ;
    System.out.println(d.display()) ;
    
} }
