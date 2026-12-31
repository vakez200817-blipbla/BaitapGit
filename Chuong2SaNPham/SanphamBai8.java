package Chuong2SaNPham;

import java.util.Scanner;

public class SanphamBai8 {
    String tenSp;
    double donGia;
    double giamGia;

    public SanphamBai8() {
        tenSp = "";
        donGia = 0;
        giamGia = 0;
    }

    public SanphamBai8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public SanphamBai8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    double getThueNhapKhau() {
        return donGia * 0.1;
    }

    void nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();

        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        SanphamBai8 sp1 = new SanphamBai8("May tinh", 250000, 10);
        SanphamBai8 sp2 = new SanphamBai8("Ban phim", 150000);

        System.out.println("San pham 1:");
        sp1.xuat();

        System.out.println("San pham 2:");
        sp2.xuat();
    }
}