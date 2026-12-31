package Chuong3.bai2;

public class Sinhvien extends Nguoi {
    int maSV;

    public Sinhvien(int masv){
        this.maSV = masv;
    }

    public Sinhvien(String ten1,int tuoi,int maSV){
        super(ten1,tuoi);
        this.maSV = maSV;
    }
    public void hienthi(){
        System.out.println(super.ten + " " + super.tuoi + " " + this.maSV);
    }
    public static void main(String[] args) {
        Nguoi n1 = new Nguoi("AnhKiet",18);
        n1.hienthi();
        Sinhvien sv1 = new Sinhvien("AnhKiet",18,123);
        sv1.hienthi();
    }

}
