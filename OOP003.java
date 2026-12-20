import java.util.Scanner ;



class Musician{
    private String name ;
    private String nationality ;
    private String style ;
    

    public Musician (String name, String nationality, String style) {
        this.name=name ;
        this.style=style ;
        if(nationality.equals("VN")||nationality.equals("INT")) {
            this.nationality=nationality ;
        }
        else {
            this.nationality="INVALID" ;
        }
    }

    public String getName() {
        return name ;
    } 
    public String getNationality() {
        return nationality ;
    }
    public String getStyle() {
        return style ;
    }
}


class Song {
    private String title ;
    private String genre ;
    private int year ;
    private Musician musician ;


    public Song (String title, String genre, int year, Musician musician) {
        this.title=title ;
        this.genre=genre ;
        this.year=year ;
        this.musician=musician ;
    }

    public String PrintOut() {
        if(musician.getNationality()=="INVALID") {
            return "Invalid nationality. Only 'VN' or 'INT' allowed." ;
        }
        else {
            return "Song[title="+title+", "+"genre="+genre+", "+"year="+year+", "+"Musician[name="+musician.getName()+", "+"nationality="+musician.getNationality()+", "+"style="+musician.getStyle()+"]]" ;
        }
    }
}



public class OOP003 {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in) ;
        String name=var.nextLine() ;
        String nationality=var.nextLine() ;
        String style=var.nextLine() ;
        String musicName=var.nextLine() ;
        String genre=var.nextLine() ;
        int year=var.nextInt() ;
        Musician nhacsi=new Musician(name,nationality,style)  ;
        Song cakhuc=new Song(musicName,genre,year,nhacsi) ;
        System.out.println(cakhuc.PrintOut()) ;

    }
}