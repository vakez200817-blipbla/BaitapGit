package Chuong3.bai4;
import java.util.Scanner;
public class ThuvienDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book b1 = new Book();
        b1.nhap(sc);
        b1.hienthithongtin();
        b1.inTenSach();
        System.out.println("So sach con lai:"+b1.Tinhsosachconlai());

        sc.close();
    }
}
