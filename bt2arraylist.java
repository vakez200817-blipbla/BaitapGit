import java.util.Scanner;
import java.util.ArrayList;

public class bt2arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            double x = sc.nextDouble();
            ds.add(x);
        }

        double tong = 0;

        System.out.println("Danh sach: " + ds);

        for (int i = 0; i < ds.size(); i++) {
            tong += ds.get(i);
        }

        System.out.println("Tong = " + tong);

        if (ds.size() > 0) {
            double tbc = tong / ds.size();
            System.out.println("Trung binh cong = " + tbc);
        }
    }
}
