package Chuong2Employee;

public class Employee {
    String hoTen;
    String cccd;

    public Employee() {
        hoTen = "Anh kiet";
        cccd = "01234567890";
    }

    public Employee(String hoten, String cccd) {
        hoTen = hoten;
        this.cccd = cccd;
    }

    void hienthi() {
        System.out.println("Ho ten la: " + hoTen);
        System.out.println("CCCD la: " + cccd);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.hienthi();

        Employee e2 = new Employee();
        e2.hienthi();
    }
}
