package Chuong3.bai3;

public class Main {
    public static void main(String[] args) {
        Hinhtron ht1 = new Hinhtron(5);
        System.out.println("Dien tich hinh tron: " + ht1.Dientich());

        Hinhtamgiac tg1 = new Hinhtamgiac(7, 10);
        System.out.println("Dien tich hinh tam giac: " + tg1.Dientich());
    }
}
