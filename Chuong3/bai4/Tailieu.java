package Chuong3.bai4;
import java.util.Scanner;
public class Tailieu {
    protected String maTailieu;
    public Tailieu(){

    }
    public Tailieu(String Tailieu){
        this.maTailieu = Tailieu;
    }
    public void nhap(Scanner sc){
        System.out.println("Nhap tai lieu ");
        maTailieu = sc.nextLine();
    }
    public void hienthithongtin(){
        System.out.println("ma Tai lieu: "+maTailieu);
    }

}
