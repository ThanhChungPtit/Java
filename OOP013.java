import java.util.Scanner ;

class Book{
    private String bookID ;
    private String title ;
    private String author ;
    

    public Book(String bookID, String title, String author) {
        this.bookID=bookID ;
        this.title=title ;
        this.author=author ;
    }

    public String getBookID() {
        return this.bookID ;
    }
    public String getTitle() {
        return this.title ;
    }
    public String getAuthor() {
        return this.author ;
    }
}



class Borrow{
    private String borrowID ;
    private Book book ;
    private String borrower ;
    private int days ;

    public Borrow(String borrowID,Book book, String borrower, int days) {
        this.borrowID=borrowID ;
        this.book=book ;
        this.borrower=borrower ;
        this.days=days ;
    }
    public float calculate() {
        return Math.round(this.days*5000*10.0f) /10.0f ;
    }




    public String Title () {
        return "--- Phiếu mượn sách ---" ;
    }
    public String Maphieu() {
        return "Mã phiếu: "+this.borrowID ;
    }
    public String NguoiMuon() {
        return "Người mượn: "+this.borrower ;
    }
    public String Sach() {
        return "Sách: "+book.getTitle() ;
    }
    public String MaSach() {
        return " (Mã: "+book.getBookID()+")"+" - "+book.getAuthor() ;
    }
    public String SoNgayMuon() {
        return "Số ngày mượn: "+this.days ;
    }
    public String PhiMuon () {
        return "Phí mượn: "+this.calculate() ;
    }



    public void Display() {
        System.out.println(this.Title()) ;
        System.out.println(this.Maphieu()) ;
        System.out.println(this.NguoiMuon()) ;
        System.out.print(this.Sach()) ;
        System.out.println(this.MaSach()) ;
        System.out.println(this.SoNgayMuon()) ;
        System.out.println(this.PhiMuon()) ;
    }


}


public class OOP013 {
    public static void main (String[] args) {
        Scanner var=new Scanner(System.in) ;
        String bookID=var.nextLine() ;
        String title=var.nextLine() ;
        String author=var.nextLine() ;
        String borrowID=var.nextLine() ;
        String borrower=var.nextLine() ;
        int days=var.nextInt() ;
        Book sach=new Book(bookID,title,author) ;
        Borrow muon=new Borrow(borrowID,sach,borrower,days) ;
        muon.Display();
    }
}
