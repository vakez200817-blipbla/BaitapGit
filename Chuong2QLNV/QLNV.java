package Chuong2QLNV;

public class QLNV {

    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public QLNV() {
        maNhanVien = "NV01";
        hoTen = "Kiet";
        luongCoBan = 5000000;
        soNgayCong = 26;
    }

    public QLNV(String ma, String ten, double luong, int ngay) {
        maNhanVien = ma;
        hoTen = ten;
        setLuongCoBan(luong);
        setSoNgayCong(ngay);
    }

    public String getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(String ma) {
        maNhanVien = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String ten) {
        hoTen = ten;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luong) {
        if (luong > 0) {
            luongCoBan = luong;
        }
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int ngay) {
        if (ngay >= 0 && ngay <= 31) {
            soNgayCong = ngay;
        }
    }

    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26;
    }

    public void hienthi() {
        System.out.println("Mã nhân viên: " + maNhanVien);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Lương cơ bản: " + luongCoBan);
        System.out.println("Số ngày công: " + soNgayCong);
        System.out.println("Lương thực lĩnh: " + tinhLuongThucLinh());
    }
    public static void main(String[] args) {
    QLNV nv1 = new QLNV();
    nv1.hienthi();

    QLNV nv2 = new QLNV("NV02", "Kiet", 8000000, 25);
    nv2.hienthi();
    }
}