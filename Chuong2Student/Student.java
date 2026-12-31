package Chuong2Student;

public class Student {
    String ten;
    double diemToan;
    double diemHoa;

    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    double tinhTrungBinh() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        Student sv = new Student("AnhKiet", 8, 9);

        System.out.println("Ten sinh vien: " + sv.ten);
        System.out.println("Diem Toan: " + sv.diemToan);
        System.out.println("Diem Hoa: " + sv.diemHoa);
        System.out.println("Diem trung binh: " + sv.tinhTrungBinh());
    }
}
