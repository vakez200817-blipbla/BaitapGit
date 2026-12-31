package Chuong3.bai3;

public class Hinhtamgiac {
    private double canhDay;
    private double chieuCao;
    public Hinhtamgiac(){

    }
    public Hinhtamgiac(double canhDay, double chieuCao){
        this.canhDay = canhDay;
        this.chieuCao = chieuCao;
    }
    public double Dientich(){
        return canhDay * chieuCao/2;
    }

}
