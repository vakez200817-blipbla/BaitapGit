package Chuong2HCN;

public class HCn {
    int Dai;
    int Rong;

    public HCn() {
        Dai = 0;
        Rong = 0;
    }

    public HCn(int dai, int rong) {
        Dai = dai;
        Rong = rong;
    }

    void nhapHCN(int dai, int rong) {
        Dai = dai;
        Rong = rong;
    }

    int dien_tich() {
        return Dai * Rong;
    }

    void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {
        HCn hcn = new HCn();

        hcn.nhapHCN(5, 5);

        System.out.println("Dien tich HCN la: " + hcn.dien_tich());
        hcn.isSquare();
    }
}
