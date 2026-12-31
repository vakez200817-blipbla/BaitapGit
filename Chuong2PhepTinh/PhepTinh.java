package Chuong2PhepTinh;

public class PhepTinh {
    int x;
    int y;

    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    int tinhTong() {
        return x + y;
    }

    public static void main(String[] args) {
        PhepTinh pt = new PhepTinh(30, 20);

        System.out.println("Tong 2 so la: " + pt.tinhTong());
    }
}
