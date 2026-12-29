
import java.util.*;

// Cre by ManhNTzz
class SinhVien {
    private String id, name, tt;
    private double toan, ly, hoa, tong, uutien;

    public SinhVien() {
    }

    public SinhVien(String id, String name, double toan, double ly, double hoa) {
        this.id = id;
        this.name = name;
        this.toan = toan;
        this.ly = ly;
        this.hoa = hoa;
        if (id.substring(0, 3).equals("KV1")) {
            uutien = 0.5;
        } else if (id.substring(0, 3).equals("KV2")) {
            uutien = 1.0;
        } else {
            uutien = 2.5;
        }
        tong = toan * 2 + ly + hoa;
        if (tong + uutien >= 24) {
            tt = "TRUNG TUYEN";
        } else {
            tt = "TRUOT";
        }
    }

    private String convert(double a) {
        if (a == (int) a) {
            return (int) a + "";
        } else {
            return String.format("%.1f", a);
        }
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                convert(uutien) + " " +
                convert(tong) + " " + tt;

    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinhVien a = new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println(a);
    }
}
