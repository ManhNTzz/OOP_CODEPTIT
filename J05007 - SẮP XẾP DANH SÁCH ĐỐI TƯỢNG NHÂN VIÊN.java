
import java.util.*;

// Cre by ManhNTzz
class NhanVien implements Comparable<NhanVien> {
    private String id, name, gt, dob, dc, sdt, nk, dob_;

    public String ns(String s) {
        return s.substring(6) + s.substring(3, 5) + s.substring(0, 2);
    }

    public NhanVien(String id, String name, String gt, String dob, String dc, String sdt, String nk) {
        this.id = id;
        this.name = name;
        this.gt = gt;
        this.dob = dob;
        dob_ = ns(dob);
        this.dc = dc;
        this.sdt = sdt;
        this.nk = nk;
    }

    @Override
    public String toString() {
        return id + " " +
                name + " " +
                gt + " " +
                dob + " " +
                dc + " " +
                sdt + " " +
                nk;
    }

    @Override
    public int compareTo(NhanVien o) {
        return this.dob_.compareTo(o.dob_);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<NhanVien> arr = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= t; i++) {
            arr.add(new NhanVien(String.format("%05d", i), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(),
                    sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(arr);
        for (NhanVien x : arr) {
            System.out.println(x);
        }
    }
}
