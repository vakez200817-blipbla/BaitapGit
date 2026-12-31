import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bt4arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            ds.add(x);
        }

        Collections.sort(ds);

        System.out.println("Danh sach tang dan: " + ds);

        Collections.sort(ds, Collections.reverseOrder());

        System.out.println("Danh sach giam dan: " + ds);
    }
}
