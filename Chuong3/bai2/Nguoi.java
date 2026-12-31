package Chuong3.bai2;

public class Nguoi {
    protected String ten;
    protected int tuoi;
    public Nguoi(){

    }
    public Nguoi(String ten1, int tuoi){
        this.ten = ten1;
        this.tuoi = tuoi;
    }
    public void hienthi(){
        System.out.println(ten+"..."+tuoi);
    }
    
}

