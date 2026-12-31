package Chuong2SaNPham;

import java.util.Scanner;

public class SanPham {
    String tenSp;
    double donGia;
    double giamGia;

    public SanPham() {
        tenSp = "";
        donGia = 0;
        giamGia = 0;
    }

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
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

    void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        SanPham sp = new SanPham();

        sp.nhap();
        sp.xuat();
    }
}