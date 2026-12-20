import java.util.Scanner ;



class shape{
    private String name ;
    public shape(String name) {
        this.name=name ;
    }
    public double calculateArea() {
        return 0.0 ;
    }
    public String displayInfo() {
        return "Name"+name ;
    }
}

class Circle extends shape{
    private double radius ;

    public Circle(String name, double radius) {
        super(name) ;
        this.radius=radius ;
    }
    public double calculateArea() {
        return 3.14*radius*radius ;
    }
    public String printInfo() {
        return super.displayInfo()+"radius"+this.radius ;
    }
}

class Rectangle extends shape{
    private double length ;
    private double width ;
    public Rectangle(String name,double length,double width) {
        super(name) ;
        this.length=length ;
        this.width=width ;
    }
    public double calculate() {
        return length*width ;
    }
}
public class Kethua {
    public static void main (String[] args) {
        Circle c=new Circle("circle",5.0) ;
        System.out.println(c.calculateArea()) ;



    }
}