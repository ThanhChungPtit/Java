import java.util.Scanner ;



class Inventor {
    private String name ;
    private String field ;
    private String nationality ;



    public Inventor(String name,String field,String nationality) {
        this.name=name ;
        this.field=field ;
        if (nationality.equals("VN") || nationality.equals("INT")) {
            this.nationality = nationality;
        } else {
            this.nationality = "INVALID"; // Gán giá trị đánh dấu
        }

    }

    public String getName() {
        return this.name ;
    }
    public String getField() {
        return this.field ;
    }
    public String getNation() {
        return this.nationality ;
    }
}


class patent {
    private String title ;
    private int year ;
    private Inventor npm ;
    

    public patent(String title,int year,Inventor npm) {
        this.title=title ;
        this.year=year ;
        this.npm=npm ;
    }
    public String PrintOut() {
        if (npm.getNation()=="INVALID") {
            return "Invalid nationality. Only 'VN' or 'INT' allowed." ;
        }
        else {
            return "Patent[title="+this.title+","+" year="+this.year+","+" Inventor[name="+npm.getName()+","+" field="+npm.getField()+","+" nationality="+npm.getNation()+"]]" ;
        }
    }
}
public class OOP002 {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in) ;
        String name=var.nextLine() ;
        String field=var.nextLine() ;
        String nation=var.nextLine() ;
        String pt=var.nextLine() ;
        int    year=var.nextInt() ;
        Inventor x=new Inventor(name,field,nation) ;
        patent y=new patent(pt,year,x) ;
        System.out.println(y.PrintOut()) ;
    }
}