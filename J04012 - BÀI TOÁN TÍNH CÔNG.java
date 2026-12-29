
import java.util.*;

// Cre by ManhNTzz
class NhanVien {
    private String id, name, cv;
    private int lcb, nc, luong, lt, thuong, pc;

    public NhanVien(String id, String name, int lcb, int nc, String cv) {
        this.id = id;
        this.name = name;
        this.cv = cv;
        this.lcb = lcb;
        this.nc = nc;
        if (cv.equals("GD")) {
            pc = 250000;
        } else if (cv.equals("PGD")) {
            pc = 200000;
        } else if (cv.equals("TP")) {
            pc = 180000;
        } else {
            pc = 150000;
        }
        luong = lcb * nc;
        if (nc >= 25) {
            thuong = (int) (luong * 0.2);
        } else if (nc >= 22) {
            thuong = (int) (luong * 0.1);
        }
        lt = luong + thuong + pc;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                luong + " " +
                thuong + " " +
                pc + " " +
                lt;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NhanVien a = new NhanVien("NV01", sc.nextLine(), sc.nextInt(), sc.nextInt(), sc.next());
        System.out.println(a);
    }
}
