
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner ;
class Note{
    private int id ;
    private String date ;
    private String note ;
    public Note(int id, String date, String note) {
        this.id=id ;
        this.note=note ;
        this.date=date ;
    }

    public String FormatDate() {
        String month = date.substring(0,3) ;
        String day = date.substring(3,5) ;
        String year = date.substring(5) ;
        return day+" "+month+" "+year ;
    }
    public int getId() {
        return id ;
    }
    public String getDate() {
        return date ;
    }
    public String getNote() {
        return note ;
    }
    public String getInfo() {
       return String.format("%s | %s", FormatDate(), note);
        
    }

}
class Account {
    private String id ;
    private String name ;
    private int count = 1;
    private LinkedList<Note> note = new LinkedList<>();

    public Account(String id,String name) {
        this.id = id ;
        this.name=name ;
    }
    public void ADDNote(String date, String note) {
        this.note.add(new Note(count++, date, note)) ;
    }
    public String ShareNote(int i) {
        for(Note x:note) {
            if(x.getId()==i) return x.getNote() ;
        }
        return null ;
    }
    public String ShareDate(int i) {
        for(Note x:note) {
            if(x.getId()==i) return x.getDate() ;
        }
        return null ;
    }
    public String getId() {
        return id ;
    }
    public String getName() {
        return "Account: "+name ;
    }
    public LinkedList<Note> getNote() {
        return note ;
    }
    public void displayNote() {
        for(Note x:note) {
            System.out.println(x.getInfo()) ;
        }
    }

}
public class OOP005 {
    public static boolean isValidDate(String date) {
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        if(date.length()!=7) return false ;
        String month = date.substring(0,3) ;
        boolean validMonth = false ;
        for(String m:months) {
            if(m.equals(month)) {
                validMonth=true ;
                break ;
            }
        }
        if(!validMonth) return false ;
        try {
            int day = Integer.parseInt(date.substring(3, 5));
            int year = Integer.parseInt(date.substring(5));
            if (day < 1 || day > 31) return false; // Thêm điều kiện chặn cơ bản cho ngày hiển thị
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean invalid = false;
        if (!sc.hasNextLine()) return;
        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, Account> accounts = new LinkedHashMap<>();
        for(int i=0 ; i<n ;i++) {
            String name=sc.nextLine().trim() ;
            String id = String.format("%03d", i + 1);
            Account a = new Account(id, name);
            accounts.put(id, a);
        }
        while(sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+", 3);
            if(parts.length<3) {invalid=true ; break ;}
            String id=parts[0] ;
            String Method=parts[1] ;
            String remain=parts[2] ;
            if(!accounts.containsKey(id)) {invalid=true ; break ; }
            if(Method.equals("Add")) {
               String[] noteparts = remain.split("\\s+", 2);
               if(noteparts.length<2) {invalid=true ; break ; }
               String date=noteparts[0] ;
               String note=noteparts[1] ;
               if(!isValidDate(date)) {invalid=true ; break ;}
               accounts.get(id).ADDNote(date, note);
            }
            else if(Method.equals("Share")) {
                String[] StringParts=remain.split("\\s+", 2) ;
                if (StringParts.length<2) {invalid=true ; break ;}
                String id2=StringParts[0] ;
                int NoteNumberOf ;
                try {
                    NoteNumberOf = Integer.parseInt(StringParts[1].trim());
                } catch (NumberFormatException e) {
                    invalid = true;
                    break;
                }
                if(!accounts.containsKey(id2)) {invalid=true ; break ; }
                accounts.get(id2).ADDNote(accounts.get(id).ShareDate(NoteNumberOf), accounts.get(id).ShareNote(NoteNumberOf));
            }
            else {invalid=true ; break ; }

        }
    if(invalid) {
        System.out.println("invalid input") ;
        return ;
    }
    for(Account x:accounts.values()) {
        System.out.println(x.getName()) ;
        x.displayNote();
    }
}
}