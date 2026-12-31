package Chuong2HCNn;

public class HCN2 {

    private double chieuDai;
    private double chieuRong;

    public HCN2() {
        chieuDai = 3;
        chieuRong = 5;
    }

    public HCN2(double dai, double rong) {
        setChieuDai(dai);
        setChieuRong(rong);
    }

    public double getChieuDai() {
        return chieuDai;
    }

    public void setChieuDai(double dai) {
        if (dai > 0) {
            chieuDai = dai;
        }
    }

    public double getChieuRong() {
        return chieuRong;
    }

    public void setChieuRong(double rong) {
        if (rong > 0) {
            chieuRong = rong;
        }
    }

    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }

    public void hienthi() {
        System.out.println("Chiều dài: " + chieuDai);
        System.out.println("Chiều rộng: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Diện tích: " + tinhDienTich());
        System.out.println("Hình vuông: " + kiemTraHinhVuong());
    }

    public static void main(String[] args) {
        HCN2 h1 = new HCN2();
        h1.hienthi();

        HCN2 h2 = new HCN2(3, 5);
        h2.hienthi();
    }
}
