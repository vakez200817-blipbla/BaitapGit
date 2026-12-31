package Chuong3.bai4;
import java.util.Scanner;
public class Book extends Tailieu {
    private String tenSach;
    private int Tongsosach;
    private int soSachdangmuon;
    public Book(){

    }
    public Book(String tenSach,int Tongsosach,int soSachdangmuon){
        this.tenSach = tenSach;
        this.Tongsosach = Tongsosach;
        this.soSachdangmuon = soSachdangmuon;
    }
    public Book(String maTailieu,String tenSach,int Tongsosach,int soSachdangmuon){
        super(maTailieu);
        this.tenSach = tenSach;
        this.Tongsosach = Tongsosach;
        this.soSachdangmuon = soSachdangmuon;
    }
    @Override
    public void nhap(Scanner sc){
        super.nhap(sc);
        System.out.println("Nhap ten sach");
        tenSach = sc.nextLine();
        System.out.println("Nhap tong so sach");
        Tongsosach = sc.nextInt();
        System.out.println("Nhap so sach dang muon ");
        soSachdangmuon = sc.nextInt();
    }
    public void inTenSach(){
        System.out.println("Ten sach:"+ tenSach);
    }
    public int Tinhsosachconlai(){
        return Tongsosach - soSachdangmuon;
    }
}
