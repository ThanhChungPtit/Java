import java.util.Scanner;

class SinhVien{
    private String MSV ;
    private String Name ;
    private int age ;

    //Generate
    public SinhVien(String msv, String Ten, int tuoi){
        this.MSV=msv ;
        this.Name=Ten ;
        this.age=tuoi ;
    }
    //get
    public String getMSV() {
        return this.MSV ;
    }
    public String getName() {
        return this.Name ;
    }
    public int getage() {
        return this.age ;
    }
    //set
    public void setName(String Name) {
        this.Name=Name ;
    }
    public void setMSV(String MSV) {
        this.MSV=MSV ;
    }
    public void setage(int age) {
        this.age=age ;
    }
    public String PrintSV() {
        return "Ma sinh vien:"+MSV+"Ten sinh vien: "+Name+"Tuoi: "+age ;
    }

}


public class JavaTuan4 {
    public static void main(String[] args) {
       SinhVien s1=new SinhVien() ;
        s1.setName("Nguyen Thanh Chung");
        s1.setMSV("B22DCVT082"); 
        s1.setage(22);
        String s=s1.PrintSV() ;
        System.out.println(s);
        SinhVien s2=new SinhVien("Nguyen Thanh Chung","B22DCVT082",21) ;
        System.out.println(s2.PrintSV()) ;
    }
}
