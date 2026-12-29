
import java.util.*;

// Cre by ManhNTzz
class NhanVien {

    private String id, name, gt, dob, dc, mst, nk;

    public NhanVien(String id, String name, String gt, String dob, String dc, String mst, String nk) {
        this.id = id;
        this.name = name;
        this.gt = gt;
        this.dob = dob;
        this.dc = dc;
        this.mst = mst;
        this.nk = nk;
    }

    @Override
    public String toString() {
        return id + " "
                + name + " "
                + gt + " "
                + dob + " "
                + dc + " "
                + mst + " "
                + nk;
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

        for (NhanVien x : arr) {
            System.out.println(x);
        }
    }
}
