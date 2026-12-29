
import java.util.*;

// Cre by ManhNTzz
class SinhVien implements Comparable<SinhVien> {
    private String id, name, lop, dob;
    private double gpa;

    public String hoten(String s) {
        String a[] = s.trim().split("\\s+");
        String res = "";
        for (String x : a) {
            res += x.substring(0, 1).toUpperCase() + x.substring(1).toLowerCase() + " ";
        }
        return res;
    }

    public String ngaysinh(String s) {
        String a[] = s.split("/");
        return String.format("%02d/%02d/%d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
    }

    public SinhVien(String id, String name, String lop, String dob, double gpa) {
        this.id = id;
        this.name = hoten(name);
        this.lop = lop;
        this.dob = ngaysinh(dob);
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return id + " " +
                name + lop + " " +
                dob + " " + String.format("%.2f", gpa);
    }

    @Override
    public int compareTo(SinhVien o) {
        return Double.compare(o.gpa, this.gpa);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> arr = new ArrayList<>();
        for (int i = 1; i <= t; i++) {
            arr.add(new SinhVien(String.format("B20DCCN%03d", i), sc.nextLine(), sc.nextLine(), sc.nextLine(),
                    Double.parseDouble(sc.nextLine())));
        }
        Collections.sort(arr);
        for (SinhVien x : arr) {
            System.out.println(x);
        }
    }
}
