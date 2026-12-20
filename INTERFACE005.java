import java.util.ArrayList;
import java.util.Scanner ;

interface Identifiable{
    String getID() ;
}
interface Birthable {
    String getBirthDate() ;
}
class Citizen implements Identifiable, Birthable{
    private String name ;
    private int age ;
    private String id ;
    private String birthDate ;
    public Citizen(String name, int age, String id, String birthDate) {
        this.name=name ;
        this.age=age ;
        this.id=id ;
        this.birthDate=birthDate ;
    }
    public String getName() {
        return this.name ;
    }
    public int getAge() {
        return this.age ;
    }
    public String getID() {
        return this.id ;
    }
    public String getBirthDate() {
        return this.birthDate ;
    }

}

class Pet implements Birthable{
    private String name ;
    private String birthDate ;

    public Pet(String name, String birthDate) {
        this.name =name ;
        this.birthDate=birthDate ;
    }
    public String getName() {
        return this.name ;
    }
    public String getBirthDate () {
        return this.birthDate ;
    }
}
public class INTERFACE005 {
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in) ;
        int t=sc.nextInt() ;
        sc.nextLine() ;
        while(t-->0) {
            ArrayList<Birthable> list=new ArrayList<>() ;
            while(true) {
                String typeInput=sc.next() ;
                if(typeInput.equals("End")) {
                    break ;
                }
                else if(typeInput.equals("Citizen")) {
                    String name=sc.next() ;
                    int age=sc.nextInt() ;
                    String id=sc.next() ;
                    String birthDate=sc.next() ;
                    Citizen c=new Citizen(name,age,id,birthDate) ;
                    list.add(c) ;
                }
                else if(typeInput.equals("Pet")) {
                    String name =sc.next() ;
                    String birthDate=sc.next() ;
                    Pet p=new Pet(name,birthDate) ;
                    list.add(p) ;
                }

            }
            String year=sc.next() ;
            for(Birthable x:list) {
                if(x.getBirthDate().endsWith(year)) {
                    System.out.println(x.getBirthDate()) ;
                }
            }
        }


    }
}